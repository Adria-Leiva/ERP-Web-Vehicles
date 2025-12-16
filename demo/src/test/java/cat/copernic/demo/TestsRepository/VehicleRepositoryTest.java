package cat.copernic.demo.TestsRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import cat.copernic.demo.entities.Localitzacio;
import cat.copernic.demo.entities.Vehicle;
import cat.copernic.demo.repository.LocalitzacioRepository;
import cat.copernic.demo.repository.VehicleRepository;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class VehicleRepositoryTest {

    @Autowired
    private VehicleRepository vehicleRepo;

    @Autowired
    private LocalitzacioRepository localitzacioRepo;

    @Test
    void testCrudVehicle() {

        System.out.println("\n===== INICIANDO TEST CRUD VEHICLE =====");

        /*
         * 1. CREATE Localitzacio
         */
        Localitzacio loc = new Localitzacio("08001",
                "Barcelona Centre",
                "Carrer Major 123",
                41.3870,
                2.1700
        );

        loc = localitzacioRepo.save(loc);
        assertThat(loc.getCodiPostal()).isNotNull();
        System.out.println("CREATE LOCALITZACIO OK -> ID: " + loc.getCodiPostal());


        /*
         * 2. CREATE Vehicle (requiere Localitzacio)
         */
        Vehicle v = new Vehicle(
                "1234ABC",
                true,
                loc,
                4,
                "Seat Leon",
                95000,
                "Vehicle en buen estado",
                "foto demo".getBytes()
        );

        v.setLocalitzacio(loc);
        System.out.println(v.getLocalitzacio()); // relación obligatoria
        v = vehicleRepo.save(v);

        assertThat(v.getMatricula()).isEqualTo("1234ABC");
        System.out.println("CREATE VEHICLE OK -> Matricula: " + v.getMatricula());


        /*
         * 3. READ
         */
        Vehicle v2 = vehicleRepo.findById("1234ABC").orElse(null);
        assertThat(v2).isNotNull();
        System.out.println("READ OK -> Modelo: " + v2.getModel());


        /*
         * 4. UPDATE
         */
        v2.setModel("Seat Leon - Updated");
        vehicleRepo.save(v2);

        Vehicle updated = vehicleRepo.findById("1234ABC").orElse(null);
        assertThat(updated.getModel()).isEqualTo("Seat Leon - Updated");
        System.out.println("UPDATE OK -> Nuevo modelo: " + updated.getModel());


        /*
         * 5. DELETE Vehicle
         */
        vehicleRepo.deleteById("1234ABC");
        boolean existsVehicle = vehicleRepo.existsById("1234ABC");
        assertThat(existsVehicle).isFalse();
        System.out.println("DELETE VEHICLE OK");


        /*
         * 6. DELETE Localitzacio
         * (debe borrarse sin problemas porque ya no tiene vehicles)
         */
        localitzacioRepo.deleteById(loc.getCodiPostal());
        boolean existsLoc = localitzacioRepo.existsById(loc.getCodiPostal());
        assertThat(existsLoc).isFalse();
        System.out.println("DELETE LOCALITZACIO OK");


        System.out.println("===== TEST FINALIZADO CON ÉXITO =====\n");
    }
}
