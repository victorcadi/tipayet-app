package re.tipayet.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.tipayet.app.entity.Plat;

public interface PlatRepository extends JpaRepository<Plat, Integer> {
}
