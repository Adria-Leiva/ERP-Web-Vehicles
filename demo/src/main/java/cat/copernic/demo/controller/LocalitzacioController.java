package cat.copernic.demo.controller;

import cat.copernic.demo.entities.Localitzacio;
import cat.copernic.demo.repository.AgentRepository;
import cat.copernic.demo.service.LocalitzacioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/localitzacions")
public class LocalitzacioController {

    private final LocalitzacioService localitzacioService;
    private final AgentRepository agentRepository;

    public LocalitzacioController(LocalitzacioService localitzacioService, AgentRepository agentRepository) {
        this.localitzacioService = localitzacioService;
        this.agentRepository = agentRepository;
    }

    @GetMapping("/nou")
    public String novaLocalitzacio(Model model) {
        model.addAttribute("localitzacio", new Localitzacio());
        model.addAttribute("agents", agentRepository.findAll());
        return "localitzacions/form";
    }

    @GetMapping("/gestio")
    public String gestioLocalitzacions(Model model) {
        model.addAttribute("localitzacions", localitzacioService.llistarTotes());
        return "localitzacions/gestio";
    }

    @GetMapping("/editar/{id}")
    public String editarLocalitzacio(@PathVariable String id, Model model) {
        model.addAttribute("localitzacio", localitzacioService.buscarPerId(id));
        model.addAttribute("agents", agentRepository.findAll());
        return "localitzacions/form";
    }

    @PostMapping("/guardar")
    public String guardarLocalitzacio(@ModelAttribute Localitzacio localitzacio, @RequestParam String agentId) {
        if (!localitzacio.getCodiPostal().matches("\\d{5}")) {
            return "redirect:/localitzacions/nou?error=invalidPostal";
        }
        try {
            localitzacioService.guardar(localitzacio, agentId);
        } catch (Exception e) {
            return "redirect:/localitzacions/nou?error=conflict";
        }
        return "redirect:/localitzacions/gestio";
    }

    @PostMapping("/eliminar/{codiPostal}")
    public String eliminarLocalitzacio(@PathVariable String codiPostal) {
        localitzacioService.eliminarPerCodiPostal(codiPostal);
        return "redirect:/localitzacions/gestio";
    }
}
