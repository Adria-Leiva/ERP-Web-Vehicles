package cat.copernic.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import cat.copernic.demo.entities.Vehicle;
import cat.copernic.demo.repository.VehicleRepository;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;
    public VehicleService(VehicleRepository vehicleRepository){
        this.vehicleRepository = vehicleRepository;
    }

    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    public Vehicle saveVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    public void deleteVehicle(String matricula) {
        vehicleRepository.deleteById(matricula);
    }

    public Vehicle getVehicleByMatricula(String matricula) {
        return vehicleRepository.findById(matricula).orElse(null);
    }

    public void ActivarVehicle(String matricula) {
        Vehicle vehicle = vehicleRepository.findById(matricula).orElse(null);
        if (vehicle != null) {
            vehicle.setDisponible(true);
            vehicleRepository.save(vehicle);
        }else{
            System.out.println("El vehicle amb matrícula " + matricula + " no existeix.");
        }
    }
}
