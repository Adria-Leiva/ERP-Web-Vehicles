package cat.copernic.demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import cat.copernic.demo.entities.Vehicle;
import cat.copernic.demo.repository.LocalitzacioRepository;
import cat.copernic.demo.service.VehicleService;

@Controller
@RequestMapping("/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;
    private final LocalitzacioRepository localitzacioRepository;

    public VehicleController(VehicleService vehicleService,
                             LocalitzacioRepository localitzacioRepository) {
        this.vehicleService = vehicleService;
        this.localitzacioRepository = localitzacioRepository;
    }

    // Formulari nou vehicle
    @GetMapping("/nou")
    public String formulariVehicle(Model model) {
        model.addAttribute("vehicle", new Vehicle());
        model.addAttribute("localitzacions", localitzacioRepository.findAll());
        return "vehicles/form";
    }

    // Guardar vehicle amb gestió d'errors
    @PostMapping("/guardar")
    public String guardarVehicle(
            @ModelAttribute Vehicle vehicle,
            @RequestParam("fotoFile") MultipartFile fotoFile,
            @RequestParam("localitzacioId") String localitzacioId
    ) {
        try {
            vehicleService.guardarVehicleFormulari(vehicle, fotoFile, localitzacioId);
        } catch (Exception e) {
            return "redirect:/vehicles/nou?error";
        }
        return "redirect:/vehicles/gestio";
    }

    // Gestio de vehicles (Dades reals o de prova si està buit)
    @GetMapping("/gestio")
    public String gestioVehicles(Model model) {
        List<Vehicle> llista = vehicleService.llistarVehicles();
        
        if (llista == null || llista.isEmpty()) {
            carregarVehiclesDeProva(model);
        } else {
            model.addAttribute("vehicles", llista);
        }

        return "vehicles/gestio";
    }

    // Mètode per carregar dades si la BD està buida
    private void carregarVehiclesDeProva(Model model) {
        Vehicle v = new Vehicle();
        v.setMatricula("TEST-123");
        v.setModel("Toyota Corolla");
        v.setDescripcio("Vehicle de prova · 5 places · Manual");
        v.setPreu(40.0);
        v.setPuntuacio(8);
        v.setDisponible(true);

        List<Vehicle> vehicles = new ArrayList<>();
        vehicles.add(v);
        model.addAttribute("vehicles", vehicles);
    }

    // Canviar disponibilitat a la base de dades
    @PostMapping("/disponible")
    public String canviarDisponibilitat(
            @RequestParam String matricula,
            @RequestParam(required = false) Boolean disponible
    ) {
        vehicleService.actualitzarEstatDisponibilitat(matricula, disponible != null && disponible);
        return "redirect:/vehicles/gestio";
    }

    // Eliminar vehicle de la base de dades
    @PostMapping("/eliminar")
    public String eliminarVehicle(@RequestParam String matricula) {
        vehicleService.eliminarPerMatricula(matricula);
        return "redirect:/vehicles/gestio";
    }

}
