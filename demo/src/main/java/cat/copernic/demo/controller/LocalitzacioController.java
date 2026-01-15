package cat.copernic.demo.controller;

import cat.copernic.demo.entities.Localitzacio;
import cat.copernic.demo.repository.AgentRepository;
import cat.copernic.demo.service.LocalitzacioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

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
        // This creates the blank object for the form to fill out
        model.addAttribute("localitzacio", new Localitzacio());
        // This provides the agents for the dropdown
        model.addAttribute("agents", agentRepository.findAll());
        return "localitzacions/form";
    }

    // List all locations
    @GetMapping("/gestio")
    public String gestioLocalitzacions(Model model) {
        model.addAttribute("localitzacions", localitzacioService.llistarTotes());
        return "localitzacions/gestio";
    }

    // Edit form
    @GetMapping("/editar/{id}")
    public String editarLocalitzacio(@PathVariable String id, Model model) {
        model.addAttribute("localitzacio", localitzacioService.buscarPerId(id));
        model.addAttribute("agents", agentRepository.findAll());
        return "localitzacions/form";
    }

    // Toggle availability
    @PostMapping("/disponible")
    public String canviarEstat(@RequestParam String codiPostal, @RequestParam Boolean estat) {
        localitzacioService.actualitzarEstat(codiPostal, estat);
        return "redirect:/localitzacions/gestio";
    }

    @PostMapping("/guardar")
    public String guardarLocalitzacio(@ModelAttribute Localitzacio localitzacio, @RequestParam String agentId) {
        try {
            localitzacioService.guardar(localitzacio, agentId);
        } catch (Exception e) {
            return "redirect:/localitzacions/gestio?error";
        }
        return "redirect:/localitzacions/gestio";
    }
}
