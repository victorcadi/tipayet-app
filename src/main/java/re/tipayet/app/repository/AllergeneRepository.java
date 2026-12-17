package re.tipayet.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import re.tipayet.app.entity.Allergene;

/** Accès aux allergènes associés aux plats. */
@RepositoryRestResource(exported = false)
public interface AllergeneRepository extends JpaRepository<Allergene, Integer> {
    /**
     * Recherche les allergènes d'un plat par son identifiant.
     *
     * @param idplat identifiant du plat concerné
     * @return allergènes enregistrés pour ce plat
     */
    java.util.List<Allergene> findAllByPlat_Idplat(Integer idplat);
}
