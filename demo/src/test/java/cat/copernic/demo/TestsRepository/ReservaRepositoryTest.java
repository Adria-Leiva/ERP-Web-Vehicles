package cat.copernic.demo.TestsRepository;

import cat.copernic.demo.entities.*;
import cat.copernic.demo.repository.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class ReservaRepositoryTest {

    @Autowired
    private ReservaRepository reservaRepo;

    @Autowired
    private VehicleRepository vehicleRepo;

    @Autowired
    private ClientRepository clientRepo;

    @Autowired
    private LocalitzacioRepository localitzacioRepo;

    @Autowired
    private AgentRepository agentRepo;

    @Test
    @Transactional
    void testCrudReserva() {

        // === DEPENDENCIAS ===
        // === CREATE Agent primero ===
        Agent agent = new Agent();
        agent.setDNI("77777777A");
        agent.setNom("Marc");
        //agent.setCognoms("Garcia");
        agent.setEmail("agent@test.com");
        agent.setPassword("1234");
        agent.setRolAgent(Agent.RolAgent.AGENT);
        agent = agentRepo.save(agent); // Persistimos primero Agent

        Localitzacio loc = new Localitzacio("08004", "Zona Gracia", "Carrer Gracia 10", 41.39, 2.16);
        loc.setAgent(agent);
        loc = localitzacioRepo.save(loc);

        Vehicle vehicle = new Vehicle();
        vehicle.setMatricula("1111ABC");
        vehicle.setDisponible(true);
        vehicle.setModel("Seat Ibiza");
        vehicle.setKilometratge(50000);
        vehicle.setDescripcio("Vehicle test");
        vehicle.setFoto("foto".getBytes());
        vehicle.setLocalitzacio(loc);
        vehicle = vehicleRepo.save(vehicle);

        Client client = new Client();
        client.setDNI("87654321B");
        client.setNom("Client Test Reserva");
        client.setCognoms("Perez");
        client.setEmail("client@test.com");
        client.setPassword("abcd");
        client = clientRepo.save(client);

        // === CREATE ===
        Reserva reserva = new Reserva();
        reserva.setVehicle(vehicle);
        reserva.setClient(client);
        reserva.setDataInici(LocalDate.now());
        reserva.setDataFi(LocalDate.now().plusDays(3));
        reserva.setImportPagat(200);
        reserva.setFiança(400);
        reserva.setAnulada(false);
        reserva.setCodiReserva("RES-002");

        reserva = reservaRepo.save(reserva);
        assertThat(reserva.getId()).isNotNull();

        // === READ ===
        Reserva found = reservaRepo.findById(reserva.getId()).orElse(null);
        assertThat(found).isNotNull();
        assertThat(found.getCodiReserva()).isEqualTo("RES-002");
        assertThat(found.getVehicle()).isNotNull();
        assertThat(found.getClient()).isNotNull();

        // === UPDATE ===
        found.setAnulada(true);
        reservaRepo.save(found);

        Reserva updated = reservaRepo.findById(found.getId()).orElse(null);
        assertThat(updated.isAnulada()).isTrue();

        // === DELETE ===
        reservaRepo.deleteById(updated.getId());
        vehicleRepo.deleteById(vehicle.getMatricula());
        clientRepo.deleteById(client.getDNI());
        localitzacioRepo.deleteById(loc.getCodiPostal());
        agentRepo.deleteById(agent.getDNI());

        assertThat(reservaRepo.existsById(updated.getId())).isFalse();
    }
}
