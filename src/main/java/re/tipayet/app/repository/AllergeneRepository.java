package re.tipayet.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.tipayet.app.entity.Allergene;

public interface AllergeneRepository extends JpaRepository<Allergene, Integer> {
}
