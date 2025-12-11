package cat.copernic.demo.repository;

import cat.copernic.demo.entities.Agent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgentRepository extends JpaRepository<Agent, String> {

}