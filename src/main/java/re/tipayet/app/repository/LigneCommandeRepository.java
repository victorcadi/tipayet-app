package re.tipayet.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.tipayet.app.entity.LigneCommande;

public interface LigneCommandeRepository extends JpaRepository<LigneCommande, Integer> {
}
