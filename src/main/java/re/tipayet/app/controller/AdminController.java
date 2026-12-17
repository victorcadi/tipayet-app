package re.tipayet.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import re.tipayet.app.entity.Allergene;
import re.tipayet.app.entity.Plat;
import re.tipayet.app.repository.CommandeRepository;
import re.tipayet.app.repository.PlatRepository;
import re.tipayet.app.service.PhotoStorageService;
import re.tipayet.app.service.AllergeneService;

import java.io.IOException;
import java.math.BigDecimal;

/**
 * Routes protégées de gestion des commandes et des plats.
 *
 * <p>Les actions de mutation reposent sur POST et sont soumises à la sécurité
 * Spring configurée dans {@link re.tipayet.app.SecurityConfig}.</p>
 *
 * <p><strong>Références fonctionnelles :</strong> UC9–16, US10–19 ; RG04–17, RG30 et critères R-10 à R-19.</p>
 */
@Controller
@RequestMapping("/gerant")
public class AdminController {
    private final PlatRepository plats; private final CommandeRepository commandes; private final AllergeneService allergenes; private final PhotoStorageService photos;
    /**
     * Initialise les dépendances de persistance et de gestion des médias.
     *
     * @param plats dépôt des plats
     * @param commandes dépôt des commandes
     * @param allergenes service de remplacement des allergènes
     * @param photos service de validation et stockage des photos
     */
    public AdminController(PlatRepository plats, CommandeRepository commandes, AllergeneService allergenes, PhotoStorageService photos) { this.plats=plats; this.commandes=commandes; this.allergenes=allergenes; this.photos=photos; }

    /**
     * Affiche l'accueil minimal du gérant avec les accès commandes et plats.
     *
     * @return nom de la vue d'accueil gérant
     */
    @GetMapping public String accueil(){return "html/g_rant_espace_g_rant";}

    /**
     * Charge les commandes à présenter dans la liste gérant.
     *
     * @param model modèle Thymeleaf de la page
     * @return nom de la vue de liste des commandes
     */
    @GetMapping("/commandes") public String commandes(Model model){model.addAttribute("commandes", commandes.findAll());return "html/g_rant_commandes";}

    /**
     * Affiche une commande et calcule les indicateurs ainsi que ses voisines.
     *
     * @param id identifiant de la commande
     * @param model données pour la fiche de traitement
     * @return vue de traitement de la commande
     */
    @GetMapping("/commandes/{id}") public String detailCommande(@PathVariable Integer id,Model model){
        var commande=commandes.findById(id).orElseThrow();
        var ordre=commandes.findAll().stream().sorted(java.util.Comparator.comparing(re.tipayet.app.entity.Commande::getDateCreation).reversed()).toList();
        int index=java.util.stream.IntStream.range(0,ordre.size()).filter(i->ordre.get(i).getIdcommande().equals(id)).findFirst().orElse(0);
        model.addAttribute("commande",commande);
        model.addAttribute("precedente",index>0?ordre.get(index-1).getIdcommande():null);
        model.addAttribute("suivante",index+1<ordre.size()?ordre.get(index+1).getIdcommande():null);
        model.addAttribute("aPreparer",ordre.stream().filter(c->!"Prête".equals(c.getStatut())).count());
        model.addAttribute("platsDisponibles",plats.findAllByOrderByNomAsc().stream().filter(p->!Boolean.FALSE.equals(p.getEstactif())&&Boolean.TRUE.equals(p.getEstdispolible())).count());
        model.addAttribute("platsTotal",plats.findAllByOrderByNomAsc().stream().filter(p->!Boolean.FALSE.equals(p.getEstactif())).count());
        return "html/g_rant_commande_traiter";
    }
    /**
     * Marque une commande comme prête et persiste son nouvel état.
     *
     * @param id identifiant de la commande à terminer
     * @return redirection vers la liste des commandes
     */
    @PostMapping("/commandes/{id}/prete") @Transactional public String prete(@PathVariable Integer id){commandes.findById(id).ifPresent(c->{c.setStatut("Prête");commandes.save(c);});return "redirect:/gerant/commandes";}

    /**
     * Charge les fiches de plat pour la gestion gérant.
     *
     * @param model modèle Thymeleaf de la page
     * @return nom de la vue du menu gérant
     */
    @GetMapping("/plats") public String liste(Model model){model.addAttribute("plats",plats.findAllByOrderByNomAsc());return "html/g_rant_menu_du_jour";}

    /**
     * Prépare le formulaire vide de création d'un plat.
     *
     * @param model modèle contenant une fiche vide et des allergènes vides
     * @return nom de la vue de création
     */
    @GetMapping("/plats/nouveau") public String nouveau(Model model){model.addAttribute("plat",new Plat());model.addAttribute("allergenesSaisis","");return "html/g_rant_ajouter_un_plat";}

    /**
     * Valide puis enregistre un plat et ses données facultatives.
     *
     * @param plat données de la fiche soumises par le formulaire
     * @param photoFile photo facultative à valider et stocker hors du JAR
     * @param allergenesSaisis libellés entrés par le gérant
     * @param redirect attributs temporaires pour les messages de validation
     * @return redirection vers le formulaire ou la liste des plats
     * <p><strong>Références fonctionnelles :</strong> UC10–13, US11, US14 et US16 ;
     * RG06–09 et critères R-11, R-14 et R-16.</p>
     */
    @PostMapping("/plats") @Transactional public String creer(@ModelAttribute Plat plat,@RequestParam(required=false) MultipartFile photoFile,@RequestParam(required=false) String allergenesSaisis,RedirectAttributes redirect){
        if(invalid(plat)){redirect.addFlashAttribute("erreur","Le nom et un prix supérieur à zéro sont obligatoires.");return "redirect:/gerant/plats/nouveau";}
        if(invalidAllergenes(allergenesSaisis)){redirect.addFlashAttribute("erreur","Chaque allergène doit contenir 50 caractères au maximum.");return "redirect:/gerant/plats/nouveau";}
        try{if(photoFile!=null&&!photoFile.isEmpty())plat.setPhoto(photos.store(photoFile));}catch(IOException|IllegalArgumentException ex){redirect.addFlashAttribute("erreur",ex.getMessage());return "redirect:/gerant/plats/nouveau";}
        if(plat.getEstdispolible()==null)plat.setEstdispolible(false);plat.setEstactif(true);Plat saved=plats.save(plat);sauverAllergenes(saved,allergenesSaisis);return "redirect:/gerant/plats";
    }
    /**
     * Charge une fiche existante et ses libellés d'allergènes pour modification.
     *
     * @param id identifiant du plat à modifier
     * @param model modèle de la vue d'édition
     * @return nom de la vue de modification
     */
    @GetMapping("/plats/{id}/modifier") public String modifier(@PathVariable Integer id,Model model){Plat plat=plats.findById(id).orElseThrow();model.addAttribute("plat",plat);model.addAttribute("allergenesSaisis",allergenes.pourPlat(id).stream().map(Allergene::getLibelle).collect(java.util.stream.Collectors.joining(", ")));return "html/g_rant_modifier_un_plat";}

    /**
     * Met à jour une fiche sans remplacer une photo existante si aucun nouveau fichier n'est fourni.
     *
     * @param id identifiant de la fiche à modifier
     * @param form données modifiées du formulaire
     * @param photoFile nouvelle photo facultative
     * @param allergenesSaisis libellés d'allergènes renseignés par le gérant
     * @param redirect attributs temporaires pour les messages de validation
     * @return redirection vers le formulaire ou la liste des plats
     * <p><strong>Références fonctionnelles :</strong> UC10–13, US12, US14 et US16 ; RG06–09 et critères R-12, R-14, R-16.</p>
     */
    @PostMapping("/plats/{id}") @Transactional public String maj(@PathVariable Integer id,@ModelAttribute Plat form,@RequestParam(required=false) MultipartFile photoFile,@RequestParam(required=false) String allergenesSaisis,RedirectAttributes redirect){Plat p=plats.findById(id).orElseThrow();if(invalid(form)){redirect.addFlashAttribute("erreur","Le nom et un prix supérieur à zéro sont obligatoires.");return "redirect:/gerant/plats/{id}/modifier";}if(invalidAllergenes(allergenesSaisis)){redirect.addFlashAttribute("erreur","Chaque allergène doit contenir 50 caractères au maximum.");return "redirect:/gerant/plats/{id}/modifier";}
        try{if(photoFile!=null&&!photoFile.isEmpty())p.setPhoto(photos.store(photoFile));}catch(IOException|IllegalArgumentException ex){redirect.addFlashAttribute("erreur",ex.getMessage());return "redirect:/gerant/plats/{id}/modifier";}
        p.setNom(form.getNom().trim());p.setPrix(form.getPrix());p.setDescription(form.getDescription());
        if(form.getEstdispolible()!=null)p.setEstdispolible(Boolean.TRUE.equals(form.getEstdispolible()));
        plats.save(p);sauverAllergenes(p,allergenesSaisis);return "redirect:/gerant/plats";}
    /**
     * Modifie uniquement la visibilité du plat dans le catalogue client.
     *
     * @param id identifiant du plat concerné
     * @return redirection vers la liste des plats
     */
    @PostMapping("/plats/{id}/visibilite") @Transactional public String visibilite(@PathVariable Integer id){plats.findById(id).ifPresent(p->{p.setEstactif(Boolean.FALSE.equals(p.getEstactif()));plats.save(p);});return "redirect:/gerant/plats";}

    /**
     * Modifie uniquement la disponibilité à la vente, sans toucher à la visibilité.
     *
     * @param id identifiant du plat concerné
     * @return redirection vers la liste des plats
     */
    @PostMapping("/plats/{id}/disponibilite") @Transactional public String disponibilite(@PathVariable Integer id){plats.findById(id).ifPresent(p->{p.setEstdispolible(!Boolean.TRUE.equals(p.getEstdispolible()));plats.save(p);});return "redirect:/gerant/plats";}

    /**
     * Masque un plat sans supprimer les données historiques associées.
     *
     * @param id identifiant du plat à masquer
     * @return redirection vers la liste des plats
     */
    @PostMapping("/plats/{id}/supprimer") @Transactional public String supprimer(@PathVariable Integer id){plats.findById(id).ifPresent(p->{p.setEstactif(false);plats.save(p);});return "redirect:/gerant/plats";}

    /** Indique si le nom ou le prix du formulaire ne respecte pas les contraintes de création. */
    private boolean invalid(Plat p){return p.getNom()==null||p.getNom().isBlank()||p.getPrix()==null||p.getPrix().compareTo(BigDecimal.ZERO)<=0;}

    /** Indique si un des libellés soumis dépasse la limite de stockage. */
    private boolean invalidAllergenes(String text){return text!=null&&java.util.Arrays.stream(text.split("[,\\n;]")).map(String::trim).anyMatch(s->s.length()>50);}

    /** Délègue le remplacement des libellés à la logique transactionnelle du service. */
    private void sauverAllergenes(Plat plat,String texte){allergenes.remplacer(plat,texte);}
}
