package cat.copernic.demo.controller;

import cat.copernic.demo.entities.Agent;
import cat.copernic.demo.entities.Client;
import cat.copernic.demo.entities.Usuari;
import cat.copernic.demo.service.AgentService;

import cat.copernic.demo.service.ClientService;
import cat.copernic.demo.service.UsuariService;
import jakarta.validation.constraints.Pattern;
import cat.copernic.demo.entities.Vehicle;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Validated
@Controller

public class AgentController {

    private final AgentService agentService;
    private final ClientService clientService;
    private final UsuariService usuariService;

    public AgentController(UsuariService usuariService,AgentService agentService, ClientService clientService) {
        this.agentService = agentService;
        this.clientService = clientService;
        this.usuariService = usuariService;
    }


    @GetMapping("/")
    public String showLandingPage(Model model) {
        return "Agent/PaginaPrincipalBase"; 
    }

    @GetMapping("/gestioAgents")
    public String showGestioAgentsAdmin(@RequestParam(required = false) String dni, Model model) {

        List<Agent> agents;

        if(dni == null || dni.isBlank()) {
            agents = agentService.findAllAgents();
        } 
        else {
            agents = agentService.findAgentsByDni(dni);
        }
        
        model.addAttribute("agents", agents);
        model.addAttribute("agentNou", new Agent());
        return "Agent/GestioAgentsAdmin";
    }

    
    @GetMapping("/validarClients")
    public String showValidarClients(Model model) {
        List<Client> clients = clientService.obtenirTotsElsClients(); 
        System.out.println("DEBUG: Se han cargado " + clients.size() + " clientes de la BD.");
        model.addAttribute("clients", clients);
        model.addAttribute("clientNou", new Client());
        return "Agent/ValidarClientsAgent"; 
    }

    @PostMapping("/agent/clients/afegir")
    public String afegirClient(@ModelAttribute Client client) {
        System.out.println("LOG: Intentant afegir client: " + client.getNom());
        clientService.saveClient(client);
        return "redirect:/validarClients";

    }
    @PostMapping("/agent/clients/editarClient")
    public String guardarEdicioClient(@ModelAttribute("client") Client client) {
        System.out.println("LOG: Intentant editar client amb DNI: " + client.getDni());
        clientService.updateClient(client.getDni(), client);
        return "redirect:/validarClients";
    }

    @PostMapping("/agent/clients/validar")
    public String validarCliente(@RequestParam("dni") String dni) {
        clientService.validarClient(dni); 
        return "redirect:/validarClients";
    }

    @PostMapping("/agent/clients/eliminar") 
    public String eliminarClient(@RequestParam("dni") String dni) {
    clientService.eliminarClient(dni);
    return "redirect:/validarClients";
    }

     @GetMapping("/agent/clients/buscar")
    public List<Usuari> buscar(
            @RequestParam(required = false) String cognom,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) 
            @Pattern(regexp = "^(\\+34)?[0-9]{9}$",message = "Formato de teléfono incorrecto" )
            String telefon) {
        return usuariService.buscarUsuaris(cognom, email, telefon);
        }

    @GetMapping("/gestioIncidencies")
    public String showGestioIncidencies() {
        return "GestioIncidenciesAdmin"; 
    }
    
    @GetMapping("/gestioReserves")
    public String showGestioReserves() {
        return "GestioReservesAdmin"; 
    }

    @PostMapping("/agents/afegir")
    public String afegirAgent(@ModelAttribute Agent agent) {
        agentService.saveAgent(agent);
        return "redirect:/gestioAgents";

    }

    @PostMapping("/agents/guardarEdicio")
    public String guardarEdicioAgent(@ModelAttribute Agent agent) {
        agentService.updateAgent(agent.getDni(), agent);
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