package cat.copernic.demo.repository;

import cat.copernic.demo.entities.Agent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AgentRepository extends JpaRepository<Agent, String> {

    // Comprova si ja existeix un usuari (agent inclòs) amb aquest DNI
    boolean existsByDni(String dni);

    // Opcional: comprovar email també
    boolean existsByEmail(String email);

    // Buscar per DNI
    List<Agent> findByDni(String dni);

    // Buscar agents per coincidència parcial del DNI (per filtrar)
    List<Agent> findByDniContaining(String dni);
}