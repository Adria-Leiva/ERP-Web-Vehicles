package cat.copernic.demo.controller;

import cat.copernic.demo.entities.Agent;
import cat.copernic.demo.entities.Reserva;
import cat.copernic.demo.service.AgentService;
import cat.copernic.demo.entities.Vehicle;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class AgentController {

    private final AgentService agentService;

    public AgentController(AgentService agentService) {
        this.agentService = agentService;
    }

    /*@GetMapping("/")
    public String showLandingPage(Model model) {
        model.addAttribute("cercaDTO", new CercaVehicleDTO()); 
        return "landingPage"; 
    }*/

    @GetMapping("/gestioAgents")
    public String showGestioAgentsAdmin(Model model) {
        List<Agent> agents = agentService.findAllAgents(); 
        model.addAttribute("agents", agents);
        model.addAttribute("agentNou", new Agent());
        return "GestioAgentsAdmin"; 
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
    public String showGestioVehicles(Model model) {
        carregarVehiclesDeProva(model);
        return "Vehicles/gestio"; 
    }

    private void carregarVehiclesDeProva(Model model) {
        List<Vehicle> llista = new ArrayList<>();

        Vehicle v1 = new Vehicle();
        v1.setMatricula("1234-BBB");
        v1.setModel("TOYOTA COROLLA");
        v1.setPuntuacio(9);
        v1.setPreu(45); 
        v1.setDescripcio("Un cotxe fantàstic per a la ciutat.");

        llista.add(v1);

        model.addAttribute("vehicles", llista);
    }

    @PostMapping("/agents/afegir")
    public String afegirAgent(@ModelAttribute("agentNou") Agent agent) {
        agentService.saveAgent(agent);
        return "redirect:/gestioAgents";
    }

    @PostMapping("/agents/guardarEdicio")
    public String guardarEdicioAgent(@ModelAttribute("agentEditat") Agent agent) {
        agentService.updateAgent(agent.getDNI(), agent);
        return "redirect:/gestioAgents"; 
    }

    @PostMapping("/agents/eliminar")
    public String eliminarAgent(@RequestParam("dniAgent") String dni) {
        agentService.deleteAgentByDni(dni);
        return "redirect:/gestioAgents"; 
    }
     
    /* Canviar per reqParameter
    @GetMapping("/cercarVehicles")
    public String processarCerca(@ModelAttribute("cercaDTO") CercaVehicleDTO cercaDTO, Model model) {
        model.addAttribute("cercaDTO", cercaDTO); 
        return "landingPage"; 
    }*/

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