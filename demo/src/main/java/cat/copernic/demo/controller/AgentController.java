package cat.copernic.demo.controller;

import cat.copernic.demo.entities.Agent;
import cat.copernic.demo.entities.Client;
import cat.copernic.demo.entities.Usuari;
import cat.copernic.demo.service.AgentService;

import cat.copernic.demo.service.ClientService;
import cat.copernic.demo.service.LocalitzacioService;
import cat.copernic.demo.service.UsuariService;
import cat.copernic.demo.entities.Vehicle;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller

public class AgentController {

    private final AgentService agentService;
    private final ClientService clientService;
    private final LocalitzacioService localitzacioService;
    private final UsuariService usuariService;

    public AgentController(AgentService agentService, ClientService clientService, LocalitzacioService localitzacioService, UsuariService usuariService) {
        this.agentService = agentService;
        this.clientService = clientService;
        this.localitzacioService = localitzacioService;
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

        // Afegir llista de localitzacions disponibles
        model.addAttribute("localitzacions", localitzacioService.llistarTotes());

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

    @GetMapping("/gestioIncidencies")
    public String showGestioIncidencies() {
        return "GestioIncidenciesAdmin"; 
    }
    
    @GetMapping("/gestioReserves")
    public String showGestioReserves() {
        return "GestioReservesAdmin"; 
    }

    @PostMapping("/agents/afegir")
    public String afegirAgent(@ModelAttribute Agent agent, @RequestParam("localitzacio") String codiPostal) {
        agentService.saveAgent(agent, codiPostal);
        return "redirect:/gestioAgents";
    }

    @PostMapping("/agents/guardarEdicio")
    public String guardarEdicioAgent(@ModelAttribute Agent agent) {
        // Busco l'usuari pel DNI de l'agent que m'arriba del formulari
        Usuari usuariAmbRol = usuariService.findById(agent.getDni()); 
        
        // Passo l'agent i l'usuari trobat al service
        agentService.updateAgent(agent.getDni(), agent, usuariAmbRol);
        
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