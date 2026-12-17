package re.tipayet.app.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import re.tipayet.app.entity.Allergene;
import re.tipayet.app.entity.Plat;
import re.tipayet.app.repository.AllergeneRepository;

import java.util.Arrays;
import java.util.List;

/**
 * Remplace les allergènes d'un plat par les libellés validés saisis par le gérant.
 *
 * <p>Les doublons sont écartés et les valeurs vides ignorées. La suppression
 * et la recréation sont exécutées dans la même transaction.</p>
 *
 * <p><strong>Références fonctionnelles :</strong> UC13, US16 et critère R-16.</p>
 */
@Service
public class AllergeneService {
    private final AllergeneRepository repository;

    /**
     * Crée le service avec le dépôt des allergènes.
     *
     * @param repository dépôt des libellés associés aux plats
     */
    public AllergeneService(AllergeneRepository repository){this.repository=repository;}
    /**
     * Retourne les allergènes actuellement enregistrés pour un plat.
     *
     * @param id identifiant du plat
     * @return allergènes persistés pour ce plat
     */
    public List<Allergene> pourPlat(Integer id){return repository.findAllByPlat_Idplat(id);}

    /**
     * Remplace atomiquement les allergènes d'un plat par les valeurs saisies.
     *
     * <p>Les libellés sont séparés par des virgules, points-virgules ou retours
     * à la ligne. Aucun allergène n'est ajouté automatiquement.</p>
     *
     * @param plat plat auquel rattacher les nouveaux libellés
     * @param saisie texte saisi par le gérant, ou {@code null} pour vider la liste
     * @throws IllegalArgumentException si un libellé dépasse 50 caractères
     */
    @Transactional public void remplacer(Plat plat,String saisie){
        repository.deleteAll(repository.findAllByPlat_Idplat(plat.getIdplat()));
        if(saisie==null)return;
        Arrays.stream(saisie.split("[,\\n;]")).map(String::trim).filter(s->!s.isBlank()).distinct().forEach(label->{
            if(label.length()>50) throw new IllegalArgumentException("Chaque allergène doit contenir 50 caractères au maximum.");
            Allergene a=new Allergene();a.setLibelle(label);a.setPlat(plat);repository.save(a);
        });
    }
}
