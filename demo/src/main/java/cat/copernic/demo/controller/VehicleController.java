package cat.copernic.demo.controller;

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

    //afegir vehicle formulario
    @GetMapping("/nou")
    public String formulariVehicle(Model model) {

        // Nuevo vehicle vacío para el formulario
        model.addAttribute("vehicle", new Vehicle());

        // Lista de localizaciones para el <select>
        model.addAttribute("localitzacions", localitzacioRepository.findAll());

        return "vehicles/form"; // HTML del formulario
    }

    //guardar formulario
    @PostMapping("/guardar")
    public String guardarVehicle(
            @ModelAttribute Vehicle vehicle,
            @RequestParam("fotoFile") MultipartFile fotoFile,
            @RequestParam("localitzacioId") String localitzacioId
    ) throws Exception {

        // Guardar vehicle usando el servicio que procesa foto + localització
        vehicleService.guardarVehicleFormulari(vehicle, fotoFile, localitzacioId);

        // Redirigir a la lista
        return "redirect:/vehicles/llista";
    }
        //llistar els vehicles
    @GetMapping("/llista")
    public String llistarVehicles(Model model) {

        model.addAttribute("vehicles", vehicleService.llistarVehicles());

        return "vehicles/llista"; // Este lo hacemos si quieres
    }
}
