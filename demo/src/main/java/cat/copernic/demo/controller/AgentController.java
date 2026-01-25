package cat.copernic.demo.controller;

import cat.copernic.demo.entities.Agent;
import cat.copernic.demo.entities.Client;
import cat.copernic.demo.entities.Usuari;
import cat.copernic.demo.service.AgentService;

import cat.copernic.demo.service.ClientService;
import cat.copernic.demo.service.UsuariService;
import jakarta.validation.constraints.Pattern;
import cat.copernic.demo.service.LocalitzacioService;
import cat.copernic.demo.service.UsuariService;
import cat.copernic.demo.entities.Vehicle;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Validated
@Controller

public class AgentController {

    private final AgentService agentService;
    private final ClientService clientService;
    private final LocalitzacioService localitzacioService;
    private final UsuariService usuariService;
    

    public AgentController(UsuariService usuariService,AgentService agentService, ClientService clientService, LocalitzacioService localitzacioService) {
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
    public String showValidarClients(@RequestParam(required = false) String nom, @RequestParam(required = false) String email,
    @RequestParam(required = false) String telefon,
    Model model) { 

        try {
        List<Usuari> clients = usuariService.buscarUsuarisFiltres(nom, email, telefon);
        model.addAttribute("clients", clients);
        model.addAttribute("clientNou", new Usuari());
        } catch (IllegalArgumentException e) {
            model.addAttribute("clients", new ArrayList<>()); 
            model.addAttribute("error", e.getMessage());
            model.addAttribute("clientNou", new Usuari());
        }
        return "Agent/ValidarClientsAgent"; 
    }

    @PostMapping("/agent/clients/afegir")
    public String afegirClient(
        @ModelAttribute("clientNou") Client client,
        Model model) 
    {

        Optional<String> error = clientService.saveClient(client);

        if (error.isPresent()) {
            model.addAttribute("error", error.get());
            model.addAttribute("clientNou", client);
            // Recarregar la llista de clients per mostrar-la novament
            model.addAttribute("clients",usuariService.findAllClients());
            return "Agent/ValidarClientsAgent";
        }   

        return "redirect:/validarClients";
    }

    @PostMapping("/agent/clients/editarClient")
    public String editarClient(@ModelAttribute("client") Client client, 
    RedirectAttributes flash) {
        
        try {
            clientService.updateClient(client.getDni(), client);
            flash.addFlashAttribute("success", "Client actualitzat correctament.");
        } catch (Exception e) {
            flash.addFlashAttribute("error", "Error en actualitzar el client: " + e.getMessage());
        }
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
        return usuariService.buscarUsuarisFiltres(cognom, email, telefon);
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
    public String afegirAgent(@ModelAttribute Agent agent, @RequestParam(value = "localitzacio", required = false) String codiPostal) {
        agentService.saveAgent(agent, codiPostal);
        return "redirect:/gestioAgents";
    }

    @PostMapping("/agents/guardarEdicio")
    public String guardarEdicioAgent(@ModelAttribute Agent agent, @RequestParam(value = "localitzacio", required = false) String codiPostal) {
        agentService.updateAgent(agent.getDni(), agent, codiPostal);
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

    @PutMapping("/reserves/{dni}/validar")
    public Reserva validarReserva(@PathVariable Long dni) {
        return agentService.validarReserva(dni);
    }

    @DeleteMapping("/reserves/{dni}")
    public void eliminarReserva(@PathVariable Long dni) {
        agentService.eliminarReserva(dni);
    }
    */
}