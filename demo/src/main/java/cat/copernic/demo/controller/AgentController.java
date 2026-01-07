package cat.copernic.demo.controller;

import cat.copernic.demo.entities.Agent;
import cat.copernic.demo.service.AgentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
public class AgentController {

    private final AgentService agentService;

    public AgentController(AgentService agentService) {
        this.agentService = agentService;
    }


    @GetMapping("/")
    public String showLandingPage(Model model) {
        return "PaginaPrincipalAdmin"; 
    }

    @GetMapping("/gestioAgents")
    public String showGestioAgentsAdmin(@RequestParam(value = "dni", required = false) String dni, Model model) {

        List<Agent> agents;

        if (dni == null || dni.isBlank()) {
            agents = agentService.findAllAgents();
        } else {
            agents = agentService.findAgentsByDni(dni);
        }

        model.addAttribute("agents", agents);
        model.addAttribute("agentNou", new Agent());
        model.addAttribute("dniFiltre", dni);
        return "Agent/GestioAgentsAdmin";
    }
    
    @GetMapping("/validarClients")
    public String showValidarClients() {
        return "ValidarClientsAdmin"; 
    }

    @GetMapping("/gestioIncidencies")
    public String showGestioIncidencies() {
        return "GestioIncidenciesAdmin"; 
    }
    
    @GetMapping("/gestioReserves")
    public String showGestioReserves() {
        return "GestioReservesAdmin"; 
    }
    
    @GetMapping("/gestioVehicles")
    public String showGestioVehicles() {
        return "GestioVehiclesAdmin"; 
    }

    @PostMapping("/agents/afegir")
    public String afegirAgent(@ModelAttribute Agent agent) {
        agentService.saveAgent(agent);
        return "redirect:/gestioAgents";

    }

    @PostMapping("/agents/guardarEdicio")
    public String guardarEdicioAgent(@ModelAttribute Agent agent) {
        agentService.updateAgent(agent.getDNI(), agent);
        return "redirect:/gestioAgents";
    }

    @PostMapping("/agents/eliminar")
    public String eliminarAgent(@RequestParam String dni) {
        agentService.deleteAgentByDni(dni);
        return "redirect:/gestioAgents";
    }
    
    


    

    /*
    @GetMapping("/reserves")
    public List<Reserva> getAllReserves() {
        return agentService.getAllReserves();
    }

    @PostMapping("/reserves")
    public Reserva crearReserva(@RequestBody Reserva reserva) {
        return agentService.crearReserva(reserva);
    }

    @PutMapping("/reserves/{id}/validar")
    public Reserva validarReserva(@PathVariable Long id) {
        return agentService.validarReserva(id);
    }

    @DeleteMapping("/reserves/{id}")
    public void eliminarReserva(@PathVariable Long id) {
        agentService.eliminarReserva(id);
    }
    */
}