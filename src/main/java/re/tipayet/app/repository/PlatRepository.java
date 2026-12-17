package re.tipayet.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import re.tipayet.app.entity.Plat;

/**
 * Requêtes de persistance des fiches de plat.
 *
 * @see Plat
 */
@RepositoryRestResource(exported = false)
public interface PlatRepository extends JpaRepository<Plat, Integer> {
    /**
     * Retourne tous les plats triés alphabétiquement pour l'administration.
     *
     * @return liste de plats triée par nom
     */
    java.util.List<Plat> findAllByOrderByNomAsc();

    /**
     * Retourne les plats visibles, y compris les anciennes lignes sans état actif.
     *
     * @return plats actifs ou dont la visibilité historique est inconnue, triés par nom
     */
    java.util.List<Plat> findByEstactifTrueOrEstactifIsNullOrderByNomAsc();
}
