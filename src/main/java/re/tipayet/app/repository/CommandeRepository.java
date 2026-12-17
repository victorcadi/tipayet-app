package re.tipayet.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.tipayet.app.entity.Commande;

public interface CommandeRepository extends JpaRepository<Commande, Integer> {
}
