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

    // Unified list method
    public List<Vehicle> llistarVehicles() {
        return vehicleRepository.findAll();
    }

    public Vehicle getVehicleByMatricula(String matricula) {
        return vehicleRepository.findById(matricula).orElse(null);
    }

    // Matches the controller's delete call
    public void eliminarPerMatricula(String matricula) {
        vehicleRepository.deleteById(matricula);
    }

    // Dynamic toggle for availability (Better than just "Activar")
    public void actualitzarEstatDisponibilitat(String matricula, boolean estat) {
        Vehicle vehicle = vehicleRepository.findById(matricula).orElse(null);
        if (vehicle != null) {
            vehicle.setDisponible(estat);
            vehicleRepository.save(vehicle);
        }
    }

    // The main save method with the fix for your error!
    public void guardarVehicleFormulari(
            Vehicle vehicle,
            MultipartFile fotoFile,
            String localitzacioId
    ) throws Exception {

        // Check for duplicates
        if (vehicleRepository.existsById(vehicle.getMatricula())) {
            throw new Exception("Ja existeix un vehicle amb aquesta matrícula!");
        }

        // Handle the photo (using the setter from our polished Entity)
        if (fotoFile != null && !fotoFile.isEmpty()) {
            vehicle.setFotoVehicle(fotoFile.getBytes());
        }

        // Get the Location object
        Localitzacio localitzacio = localitzacioRepository.findById(localitzacioId)
                .orElseThrow(() -> new Exception("Localització no trobada"));

        // FIX: Use the correct setter name from the Entity
        vehicle.setLocalitzacio(localitzacio);

        // Save to DB
        vehicleRepository.save(vehicle);
    }
}
