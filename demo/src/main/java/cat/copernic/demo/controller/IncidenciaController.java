package cat.copernic.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import cat.copernic.demo.entities.Incidencia;
import cat.copernic.demo.service.IncidenciaService;

@Controller
@RequestMapping("/incidencies")
public class IncidenciaController {

    private final IncidenciaService incidenciaService;

    public IncidenciaController(IncidenciaService incidenciaService) {
        this.incidenciaService = incidenciaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("incidencies", incidenciaService.findAll());
        return "incidencies/lista";
    }

    @GetMapping("/nova")
    public String mostrarFormulario(Model model) {
        model.addAttribute("incidencia", new Incidencia());
        return "incidencies/form";
    }

    @PostMapping
    public String guardar(@ModelAttribute Incidencia incidencia) {
        incidenciaService.save(incidencia);
        return "redirect:/incidencies";
    }
}
