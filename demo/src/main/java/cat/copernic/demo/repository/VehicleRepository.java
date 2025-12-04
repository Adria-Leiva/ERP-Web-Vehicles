package cat.copernic.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import cat.copernic.demo.entities.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, String> {

    
}
