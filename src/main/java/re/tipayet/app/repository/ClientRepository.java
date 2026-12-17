package re.tipayet.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.tipayet.app.entity.Client;

public interface ClientRepository extends JpaRepository<Client, Integer> {
}
