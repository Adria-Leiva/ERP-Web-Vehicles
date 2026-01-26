package cat.copernic.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import cat.copernic.demo.entities.Incidencia;
import cat.copernic.demo.entities.Vehicle;
import cat.copernic.demo.repository.DocumentacioIncidenciaRepositoryNoSQL;
import cat.copernic.demo.service.IncidenciaService;
import cat.copernic.demo.service.VehicleService;
import cat.copernic.demo.service.LocalitzacioService;
import java.util.List;

@Controller
@RequestMapping("/incidencies")
public class IncidenciaController {

    private final IncidenciaService incidenciaService;
    private final VehicleService vehicleService;
    private final LocalitzacioService localitzacioService;
    private final DocumentacioIncidenciaRepositoryNoSQL documentacioRepo;

    public IncidenciaController(IncidenciaService incidenciaService, 
                                VehicleService vehicleService, 
                                LocalitzacioService localitzacioService,
                                DocumentacioIncidenciaRepositoryNoSQL documentacioRepo) {
        this.incidenciaService = incidenciaService;
        this.vehicleService = vehicleService;
        this.localitzacioService = localitzacioService;
        this.documentacioRepo = documentacioRepo;
    }

    @GetMapping("/gestio")
    public String mostrarGestioIncidencies(Model model, 
                                          @RequestParam(required = false) String localitzacioId,
                                          @RequestParam(required = false) String matricula) {
        
        model.addAttribute("vehicles", vehicleService.filtrarVehicles(localitzacioId, matricula, null, null, null));
        model.addAttribute("incidencies", incidenciaService.findAll());
        model.addAttribute("localitzacions", localitzacioService.llistarTotes());
        
        return "Incidencies/gestioIncidencies"; 
    }

    @PostMapping("/crear")
    public String crearIncidencia(@RequestParam String matricula,
                                  @RequestParam String descripcio,
                                  @RequestParam(required = false) Double cost) {
        
        Incidencia novaIncidencia = new Incidencia();
        novaIncidencia.setDescripcio(descripcio);
        novaIncidencia.setCost(cost);
        novaIncidencia.setDataInici(java.time.LocalDateTime.now());
        novaIncidencia.setEstat("OBERTA");
        
        Vehicle v = vehicleService.getVehicleByMatricula(matricula);
        novaIncidencia.setVehicle(v);
        
        incidenciaService.save(novaIncidencia);
        
        return "redirect:/incidencies/gestio";
    }

    @PostMapping("/manteniment")
    public String toggleManteniment(@RequestParam String matricula, 
                                    @RequestParam(required = false) Boolean enManteniment) {
        
        boolean estadoFinal = (enManteniment == null) ? true : !enManteniment;
        vehicleService.actualitzarEstatDisponibilitat(matricula, estadoFinal);
        
        return "redirect:/incidencies/gestio";
    }

    // --- NUEVOS MÉTODOS PARA LAS CARDS EN CURSO ---

    @PostMapping("/resoldre")
    public String resoldreIncidencia(@RequestParam Long id) {
        // Usamos el método tancarIncidencia que ya definimos en el Service
        incidenciaService.tancarIncidencia(id);
        return "redirect:/incidencies/gestio";
    }

    @PostMapping("/eliminar")
    public String eliminarIncidencia(@RequestParam Long id) {
        incidenciaService.delete(id);
        return "redirect:/incidencies/gestio";
    }

    @PostMapping("/editar")
    public String editarIncidencia(@RequestParam Long id, 
                                   @RequestParam String descripcio, 
                                   @RequestParam Double cost) {
        Incidencia inc = incidenciaService.findById(id);
        if (inc != null) {
            inc.setDescripcio(descripcio);
            inc.setCost(cost);
            incidenciaService.save(inc);
        }
        return "redirect:/incidencies/gestio";
    }
    @PostMapping("/guardar")
    public String guardarIncidencia(@ModelAttribute Incidencia incidencia, @RequestParam String matricula) {
        Vehicle v = vehicleService.getVehicleByMatricula(matricula);
        incidencia.setVehicle(v);
        
        // If it's a new incident, set the start date and status
        if (incidencia.getId() == null) {
            incidencia.setDataInici(java.time.LocalDateTime.now());
            incidencia.setEstat("OBERTA");
        }
        
        incidenciaService.save(incidencia);
        return "redirect:/incidencies/gestio";
    }
    
    @PostMapping("/archivar")
    public String archivar(@RequestParam Long id, @RequestParam("fotoFile") org.springframework.web.multipart.MultipartFile file) {
        try {
            if (!file.isEmpty()) {
                incidenciaService.archivarIncidencia(id, file.getBytes());
            }
        } catch (java.io.IOException e) {
            // Gestionar error de lectura de fitxer
        }
        return "redirect:/incidencies/arxius";
    }

    // Endpoint per veure la llista d'incidències arxivades (des de MongoDB)
    @GetMapping("/arxius")
    public String llistarArxius(Model model) {
        model.addAttribute("arxius", documentacioRepo.findAll());
        return "Incidencies/arxius"; // Crearem aquest HTML ara
    }
}
