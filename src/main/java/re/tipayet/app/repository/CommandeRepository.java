package re.tipayet.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.tipayet.app.entity.Commande;
import re.tipayet.app.entity.CommandeId;

public interface CommandeRepository extends JpaRepository<Commande, CommandeId> {
}
