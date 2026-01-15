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
        model.addAttribute("localitzacio", new Localitzacio());
        // Necessitem els agents per poder-ne triar un!
        model.addAttribute("agents", agentRepository.findAll());
        return "localitzacions/form";
    }

    @PostMapping("/guardar")
    public String guardarLocalitzacio(@ModelAttribute Localitzacio localitzacio, @RequestParam String agentId) {
        localitzacioService.guardar(localitzacio, agentId);
        return "redirect:/gestioVehicles"; // Tornem al hub principal
    }
}
