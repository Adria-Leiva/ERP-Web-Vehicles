package cat.copernic.demo.TestsRepository;

import cat.copernic.demo.entities.Agent;
import cat.copernic.demo.entities.Localitzacio;
import cat.copernic.demo.entities.Usuari;
import cat.copernic.demo.repository.AgentRepository;
import cat.copernic.demo.repository.LocalitzacioRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class LocalitzacioRepositoryTest {

    @Autowired
    private LocalitzacioRepository localitzacioRepo;

    @Autowired
    private AgentRepository agentRepo;

    @Test
    @Transactional
    void testCrudLocalitzacio() {

        // Limpieza inicial (opcional si @Transactional hace rollback)
        localitzacioRepo.deleteById("08005");
        agentRepo.deleteById("77777777A");

        // === CREATE Agent primero ===
        Agent agent = new Agent();
        agent.setDni("77777777A");
        agent.setNom("Marc");
        //agent.setCognoms("Garcia");
        agent.setEmail("agent@test.com");
        agent.setPassword("1234");
        agent.setRol(Usuari.Rol.AGENT);
        agent = agentRepo.save(agent); // Persistimos primero Agent

        // === CREATE Localitzacio ===
        Localitzacio loc = new Localitzacio(
                "08005",
                "Zona Poblenou",
                "Carrer Poblenou 10",
                41.39,
                2.20
        );
        loc.setAgent(agent); // asignamos Agent ya persistido
        loc = localitzacioRepo.save(loc); // Inserción de Localitzacio sin duplicados

        // === READ ===
        Localitzacio found = localitzacioRepo.findById("08005").orElse(null);
        assertThat(found).isNotNull();
        assertThat(found.getNom()).isEqualTo("Zona Poblenou");
        assertThat(found.getAgent()).isNotNull();
        assertThat(found.getAgent().getDni()).isEqualTo("77777777A");

        // === UPDATE ===
        found.setNom("Zona Poblenou Updated");
        localitzacioRepo.save(found);

        Localitzacio updated = localitzacioRepo.findById("08005").orElse(null);
        assertThat(updated.getNom()).isEqualTo("Zona Poblenou Updated");

        // === DELETE ===
        localitzacioRepo.deleteById("08005");
        agentRepo.deleteById(agent.getDni());
        assertThat(localitzacioRepo.existsById("08005")).isFalse();
    }
}
