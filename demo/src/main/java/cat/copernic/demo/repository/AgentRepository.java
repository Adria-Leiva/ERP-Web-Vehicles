package cat.copernic.demo.repository;

import cat.copernic.demo.entities.Agent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AgentRepository extends JpaRepository<Agent, String> {

    // Buscar un agent per DNI exacte (necessari per edit/delete)
    Optional<Agent> findByDNI(String DNI);

    // Buscar agents per coincidència parcial del DNI (per filtrar)
    List<Agent> findByDNIContaining(String DNI);
    
}