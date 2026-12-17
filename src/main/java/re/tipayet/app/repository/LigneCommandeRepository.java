package re.tipayet.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import re.tipayet.app.entity.LigneCommande;

/** Accès aux lignes enregistrées avec leurs commandes. */
@RepositoryRestResource(exported = false)
public interface LigneCommandeRepository extends JpaRepository<LigneCommande, Integer> {
}
