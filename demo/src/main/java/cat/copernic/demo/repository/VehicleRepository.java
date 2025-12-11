package cat.copernic.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cat.copernic.demo.entities.Vehicle;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, String> {

    // Para comprobar matrículas duplicadas
    boolean existsByMatricula(String matricula);
}
