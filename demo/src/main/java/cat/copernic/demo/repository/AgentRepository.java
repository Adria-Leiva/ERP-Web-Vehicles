package cat.copernic.demo.repository;

import cat.copernic.demo.entities.Agent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AgentRepository extends JpaRepository<Agent, String> {

    // Buscar un agent per DNI exacte (necessari per edit/delete)
    Optional<Agent> findByDni(String dni);

    // Buscar agents per coincidència parcial del DNI (per filtrar)
    List<Agent> findByDniContaining(String dni);

    // Comprovar si ja existeix un agent amb aquest email o DNI
    boolean existsByEmail(String email);
    boolean existsByDni(String dni);
}