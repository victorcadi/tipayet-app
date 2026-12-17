package re.tipayet.app.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import re.tipayet.app.entity.*;
import re.tipayet.app.repository.*;

import java.time.LocalDateTime;
import java.util.*;

/**
 * Contrôleur des parcours publics du catalogue, du panier et de la commande.
 *
 * <p>Le panier est conservé dans la session. À la validation, les plats,
 * quantités et prix sont revérifiés depuis la base avant l'enregistrement
 * transactionnel et la création des instantanés de commande.</p>
 *
 * <p><strong>Références fonctionnelles :</strong> UC1–8, US01–06 et US08–09 ; RG03, RG16, RG19–20,
 * RG24–27 et critères R-01 à R-09.
 */
@Controller
public class HomeController {
    private final PlatRepository plats;
    private final ClientRepository clients;
    private final CommandeRepository commandes;
    /**
     * Crée le contrôleur avec les dépôts nécessaires au parcours client.
     *
     * @param plats dépôt des fiches de plat
     * @param clients dépôt des coordonnées client
     * @param commandes dépôt des commandes et références
     */
    public HomeController(PlatRepository plats, ClientRepository clients, CommandeRepository commandes) {
        this.plats = plats; this.clients = clients; this.commandes = commandes;
    }

    /**
     * Affiche le catalogue des plats visibles et le résumé du panier de session.
     *
     * @param model données destinées au template Thymeleaf
     * @param session session du client contenant son panier
     * @return nom de la vue du menu
     */
    @GetMapping({"/", "/menu"})
    public String menu(Model model, HttpSession session) {
        model.addAttribute("plats", plats.findByEstactifTrueOrEstactifIsNullOrderByNomAsc());
        remplirResumePanier(session, model);
        return "html/client_menu_du_jour";
    }
    /**
     * Affiche la fiche d'un plat visible ; un plat masqué n'est pas accessible publiquement.
     *
     * @param id identifiant du plat
     * @param model modèle de la vue
     * @return vue de détail ou redirection vers le catalogue
     */
    @GetMapping("/plats/{id}")
    public String detail(@PathVariable Integer id, Model model) {
        return plats.findById(id)
                .filter(p -> !Boolean.FALSE.equals(p.getEstactif()))
                .map(p -> { model.addAttribute("plat", p); return "html/client_cari_poulet"; })
                .orElse("redirect:/");
    }

    /**
     * Ajoute la quantité demandée si le plat est actif, disponible et tarifé.
     *
     * @param id identifiant du plat à ajouter
     * @param quantite quantité demandée, limitée à 1–99 pour cet ajout
     * @param session session contenant le panier à mettre à jour
     * @return redirection vers le panier
     * <p><strong>Références fonctionnelles :</strong> composition du panier,
     * UC4, US04 et critères R-04 à R-06.</p>
     */
    @PostMapping("/panier/ajouter/{id}")
    public String ajouter(@PathVariable Integer id, @RequestParam(defaultValue = "1") int quantite, HttpSession session) {
        Plat p = plats.findById(id).orElse(null);
        if (p != null && !Boolean.FALSE.equals(p.getEstactif()) && Boolean.TRUE.equals(p.getEstdispolible())
                && p.getPrix() != null && p.getPrix().signum() > 0 && quantite > 0 && quantite <= 99) {
            Map<Integer,Integer> cart = cart(session);
            cart.merge(id, quantite, (oldValue, added) -> Math.min(99, oldValue + added));
        }
        return "redirect:/panier";
    }
    /**
     * Affiche les lignes et le total calculés avec les prix courants en base.
     *
     * @param session session contenant le panier
     * @param model données pour le template du panier
     * @return nom de la vue du panier
     */
    @GetMapping("/panier")
    public String panier(HttpSession session, Model model) { remplirPanier(session, model); return "html/client_mon_panier"; }
    /**
     * Remplace la quantité d'une ligne, ou la retire si la valeur est nulle ou négative.
     *
     * @param id identifiant du plat concerné
     * @param quantite nouvelle quantité demandée
     * @param session session contenant le panier
     * @return redirection vers le panier recalculé
     */
    @PostMapping("/panier/{id}")
    public String quantite(@PathVariable Integer id, @RequestParam int quantite, HttpSession session) {
        Map<Integer,Integer> cart = cart(session); if (quantite <= 0) cart.remove(id); else if (quantite <= 99) cart.put(id, quantite); return "redirect:/panier";
    }
    /**
     * Ouvre le formulaire de coordonnées uniquement si le panier n'est pas vide.
     *
     * @param session session client
     * @return formulaire de coordonnées ou redirection vers le panier
     */
    @GetMapping("/commande")
    public String formulaire(HttpSession session) { return cart(session).isEmpty() ? "redirect:/panier" : "html/client_vos_informations"; }
    /**
     * Valide la commande après relecture des plats et contrôle des coordonnées.
     *
     * <p>Les prix sont repris de la base, les noms et montants unitaires sont
     * copiés dans les lignes, puis commande et lignes sont persistées dans une
     * transaction unique.</p>
     *
     * @param prenom prénom du client
     * @param nom nom du client
     * @param telephone numéro permettant au gérant de rappeler le client
     * @param session session contenant le panier
     * @param model données de confirmation ou d'erreur
     * @param redirect attributs temporaires pour les redirections avec erreur
     * @return vue de confirmation ou retour au panier
     * <p><strong>Références fonctionnelles :</strong> enregistrement et confirmation,
     * UC5–6, UC8–9, US06, US08–09 ;
     * RG20, RG24–27 et critères R-07 à R-09.</p>
     */
    @PostMapping("/commande") @Transactional
    public String valider(@RequestParam String prenom, @RequestParam String nom, @RequestParam String telephone,
                          HttpSession session, Model model, RedirectAttributes redirect) {
        Map<Integer,Integer> cart = cart(session);
        if (prenom.isBlank() || nom.isBlank() || telephone.isBlank() || cart.isEmpty()) {
            redirect.addFlashAttribute("erreur", "Renseignez votre prénom, votre nom et votre téléphone avant de continuer.");
            return "redirect:/panier";
        }
        List<Plat> ps = plats.findAllById(cart.keySet());
        if (ps.size() != cart.size() || ps.stream().anyMatch(p -> Boolean.FALSE.equals(p.getEstactif()) || !Boolean.TRUE.equals(p.getEstdispolible()))) {
            remplirPanier(session, model); model.addAttribute("erreur", "Un plat n'est plus disponible. Vérifiez votre panier."); return "html/client_mon_panier";
        }
        if (cart.values().stream().anyMatch(q -> q == null || q <= 0 || q > 99)) {
            remplirPanier(session, model); model.addAttribute("erreur", "Les quantités doivent être comprises entre 1 et 99."); return "html/client_mon_panier";
        }
        if (ps.stream().anyMatch(p -> p.getPrix() == null || p.getPrix().signum() <= 0 || p.getNom() == null || p.getNom().isBlank())) {
            remplirPanier(session, model); model.addAttribute("erreur", "Un plat possède un prix ou un nom invalide. Contactez le gérant."); return "html/client_mon_panier";
        }
        Client c = new Client(); c.setPrenom(prenom.trim()); c.setNom(nom.trim()); c.setTelephone(telephone.trim()); clients.save(c);
        Commande co = new Commande(); co.setClient(c); co.setDateCreation(LocalDateTime.now()); co.setStatut("À préparer"); co.setReference(nouvelleReference());
        for (Plat p : ps) { int q=cart.get(p.getIdplat()); if(q<=0) continue; LigneCommande l=new LigneCommande(); l.setCommande(co); l.setPlat(p); l.setQuantite(q); l.setNomPlat(p.getNom()); l.setPrixUnitaire(p.getPrix()); co.getLignes().add(l); }
        java.math.BigDecimal total=co.getLignes().stream().map(l->l.getPrixUnitaire().multiply(java.math.BigDecimal.valueOf(l.getQuantite()))).reduce(java.math.BigDecimal.ZERO,java.math.BigDecimal::add);
        commandes.save(co); session.removeAttribute("panier"); model.addAttribute("commande", co);model.addAttribute("total",total);return "html/client_commande_confirm_e";
    }
    /** Prépare les lignes, quantités et total du panier pour sa page dédiée. */
    private void remplirPanier(HttpSession session, Model model) {
        Map<Integer,Integer> cart=cart(session); List<Plat> items=plats.findAllById(cart.keySet());
        java.math.BigDecimal total=java.math.BigDecimal.ZERO;
        for(Plat p:items) if(p.getPrix()!=null && p.getPrix().signum()>=0) total=total.add(p.getPrix().multiply(java.math.BigDecimal.valueOf(cart.getOrDefault(p.getIdplat(),0))));
        model.addAttribute("lignes",cart); model.addAttribute("plats",items); model.addAttribute("total",total);
    }
    /** Prépare le compteur et le résumé du panier affichés avec le catalogue. */
    private void remplirResumePanier(HttpSession session, Model model) {
        Map<Integer,Integer> cart=cart(session); List<Plat> items=plats.findAllById(cart.keySet());
        java.math.BigDecimal total=java.math.BigDecimal.ZERO;
        for(Plat p:items) if(p.getPrix()!=null && p.getPrix().signum()>=0) total=total.add(p.getPrix().multiply(java.math.BigDecimal.valueOf(cart.getOrDefault(p.getIdplat(),0))));
        model.addAttribute("platsPanier",items); model.addAttribute("lignesPanier",cart); model.addAttribute("totalPanier",total);
        model.addAttribute("nombreArticlesPanier", cart.values().stream().mapToInt(Integer::intValue).sum());
    }
    /** Génère une référence de commande et vérifie son unicité avant usage. */
    private String nouvelleReference(){String reference;do{reference="TP-"+UUID.randomUUID().toString().replace("-","").substring(0,12).toUpperCase(Locale.ROOT);}while(commandes.existsByReference(reference));return reference;}

    /** Retourne le panier de session ou en crée un vide au premier accès. */
    private Map<Integer,Integer> cart(HttpSession s) { Object value=s.getAttribute("panier"); if(value instanceof Map<?,?> m) { @SuppressWarnings("unchecked") Map<Integer,Integer> cart=(Map<Integer,Integer>)m; return cart; } Map<Integer,Integer> cart=new LinkedHashMap<>(); s.setAttribute("panier",cart); return cart; }
}
