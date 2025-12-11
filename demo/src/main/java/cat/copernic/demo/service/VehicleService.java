package cat.copernic.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import cat.copernic.demo.entities.Localitzacio;
import cat.copernic.demo.entities.Vehicle;
import cat.copernic.demo.repository.LocalitzacioRepository;
import cat.copernic.demo.repository.VehicleRepository;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;
    private final LocalitzacioRepository localitzacioRepository;

    public VehicleService(VehicleRepository vehicleRepository,
                          LocalitzacioRepository localitzacioRepository) {

        this.vehicleRepository = vehicleRepository;
        this.localitzacioRepository = localitzacioRepository;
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
        } else {
            System.out.println("El vehicle amb matrícula " + matricula + " no existeix.");
        }
    }


    // Guardar vehicle con foto + objeto Localitzacio

    public void guardarVehicleFormulari(
            Vehicle vehicle,
            MultipartFile fotoFile,
            String localitzacioId
    ) throws Exception {

        // Validación: matrícula duplicada
        if (vehicleRepository.existsById(vehicle.getMatricula())) {
            throw new Exception("Ja existeix un vehicle amb aquesta matrícula!");
        }

        // Convertir archivo a bytes (si hay)
        if (fotoFile != null && !fotoFile.isEmpty()) {
            vehicle.setFoto(fotoFile.getBytes());
        }

        // Obtener objeto Localitzacio desde la BD
        Localitzacio localitzacio = localitzacioRepository.findById(localitzacioId)
                .orElseThrow(() -> new Exception("Localització no trobada"));

        // Reemplazar localitzacioVehicle (ManyToOne)
        //vehicle.setLocalitzacioVehicle(localitzacio); dona error

        // Guardar vehicle
        vehicleRepository.save(vehicle);
    }

    // Lista para mostrar vehicles
    public List<Vehicle> llistarVehicles() {
        return vehicleRepository.findAll();
    }
}
