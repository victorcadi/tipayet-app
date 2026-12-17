package re.tipayet.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import re.tipayet.app.entity.Client;

/** Accès aux coordonnées des clients liés aux commandes. */
@RepositoryRestResource(exported = false)
public interface ClientRepository extends JpaRepository<Client, Integer> {
}
