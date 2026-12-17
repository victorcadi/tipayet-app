package re.tipayet.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import re.tipayet.app.entity.Commande;

/** Requêtes de persistance et de recherche des commandes. */
@RepositoryRestResource(exported = false)
public interface CommandeRepository extends JpaRepository<Commande, Integer> {
    /**
     * Vérifie si une référence de commande est déjà utilisée.
     *
     * @param reference référence à vérifier
     * @return {@code true} si une commande porte déjà cette référence
     */
    boolean existsByReference(String reference);

    /**
     * Recherche une commande à partir de sa référence publique.
     *
     * @param reference référence recherchée
     * @return commande correspondante si elle existe
     */
    java.util.Optional<Commande> findByReference(String reference);
}
