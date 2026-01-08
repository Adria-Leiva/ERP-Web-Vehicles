package cat.copernic.demo.repository;

import cat.copernic.demo.entities.Agent;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AgentRepository extends JpaRepository<Agent, String> {

    Optional<Agent> findByDni(String DNI);
}
