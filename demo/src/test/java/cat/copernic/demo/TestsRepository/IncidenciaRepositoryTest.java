package cat.copernic.demo.TestsRepository;

import cat.copernic.demo.entities.Incidencia;
import cat.copernic.demo.entities.Localitzacio;
import cat.copernic.demo.entities.Vehicle;
import cat.copernic.demo.repository.IncidenciaRepository;
import cat.copernic.demo.repository.LocalitzacioRepository;
import cat.copernic.demo.repository.VehicleRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class IncidenciaRepositoryTest {

    @Autowired
    private IncidenciaRepository incidenciaRepo;

    @Autowired
    private VehicleRepository vehicleRepo;

    @Autowired
    private LocalitzacioRepository localitzacioRepo;

    @Test
    void testCrudIncidencia() {

        System.out.println("\n===== INICIANDO TEST CRUD INCIDENCIA =====");

        /*
         * 1. CREATE Localitzacio (necesaria para Vehicle)
         */
        Localitzacio loc = new Localitzacio();
        loc.setCodiPostal("08002");
        loc.setNom("Barcelona Centre");
        loc.setAdreca("Carrer Test 1");
        loc.setLatitud(41.38);
        loc.setLongitud(2.17);

        loc = localitzacioRepo.save(loc);
        assertThat(loc.getCodiPostal()).isNotNull();
        System.out.println("CREATE LOCALITZACIO OK");

        /*
         * 2. CREATE Vehicle (necesario para Incidencia)
         */
        Vehicle v = new Vehicle();
        v.setMatricula("9999XYZ");
        v.setDisponible(true);
        v.setModel("Toyota Corolla");
        v.setKilometratge(50000);
        v.setDescripcio("Vehicle de prova");
        v.setFotoVehicle("foto".getBytes());
        v.setLocalitzacio(loc);

        v = vehicleRepo.save(v);
        assertThat(v.getMatricula()).isEqualTo("9999XYZ");
        System.out.println("CREATE VEHICLE OK");

        /*
         * 3. CREATE Incidencia
         */
        Incidencia inc = new Incidencia();
        inc.setDescripcio("Avaria al motor");
        inc.setDataInici(LocalDateTime.now());
        inc.setEstat("OBERTA");
        inc.setCost(250.50);
        inc.setVehicle(v);

        inc = incidenciaRepo.save(inc);
        assertThat(inc.getId()).isNotNull();
        System.out.println("CREATE INCIDENCIA OK -> ID: " + inc.getId());

        /*
         * 4. READ
         */
        Incidencia inc2 = incidenciaRepo.findById(inc.getId()).orElse(null);
        assertThat(inc2).isNotNull();
        assertThat(inc2.getDescripcio()).isEqualTo("Avaria al motor");
        System.out.println("READ OK");

        /*
         * 5. UPDATE
         */
        inc2.setEstat("TANCADA");
        inc2.setDataFi(LocalDateTime.now());
        incidenciaRepo.save(inc2);

        Incidencia updated = incidenciaRepo.findById(inc.getId()).orElse(null);
        assertThat(updated.getEstat()).isEqualTo("TANCADA");
        assertThat(updated.getDataFi()).isNotNull();
        System.out.println("UPDATE OK");

        /*
         * 6. DELETE Incidencia
         */
        incidenciaRepo.deleteById(inc.getId());
        boolean existsInc = incidenciaRepo.existsById(inc.getId());
        assertThat(existsInc).isFalse();
        System.out.println("DELETE INCIDENCIA OK");

        /*
         * 7. CLEAN UP Vehicle y Localitzacio
         */
        vehicleRepo.deleteById(v.getMatricula());
        localitzacioRepo.deleteById(loc.getCodiPostal());

        System.out.println("===== TEST FINALIZADO CON ÉXITO =====\n");
    }
}
