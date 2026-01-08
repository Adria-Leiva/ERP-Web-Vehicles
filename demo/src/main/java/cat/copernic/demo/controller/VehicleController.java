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

    //Formulari nou vehicle

    @GetMapping("/nou")
    public String formulariVehicle(Model model) {

        model.addAttribute("vehicle", new Vehicle());
        model.addAttribute("localitzacions", localitzacioRepository.findAll());

        return "vehicles/form";
    }

    //Guardar vehicle
    @PostMapping("/guardar")
    public String guardarVehicle(
            @ModelAttribute Vehicle vehicle,
            @RequestParam("fotoFile") MultipartFile fotoFile,
            @RequestParam("localitzacioId") String localitzacioId
    ) throws Exception {

        vehicleService.guardarVehicleFormulari(vehicle, fotoFile, localitzacioId);
        return "redirect:/vehicles/gestio";
    }

    //Gestio de vehicles (Amb vehicle hard-coded per proves)
    @GetMapping("/gestio")
    public String gestioVehicles(Model model) {

        // Temporal: dades de prova
        carregarVehiclesDeProva(model);

        // Quan la BD funcioni, substitueix la línia de dalt per:
        // model.addAttribute("vehicles", vehicleService.llistarVehicles());

        return "vehicles/gestio";
    }

    //Vehicle de prova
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

    @PostMapping("/disponible")
    public String canviarDisponibilitat(
            @RequestParam String matricula,
            @RequestParam(required = false) Boolean disponible
    ) {
        System.out.println("Disponibilitat canviada: " + matricula + " → " + disponible);
        return "redirect:/vehicles/gestio";
    }

    @PostMapping("/eliminar")
    public String eliminarVehicle(@RequestParam String matricula) {
        System.out.println("Eliminar vehicle: " + matricula);
        return "redirect:/vehicles/gestio";
    }

}
