package cat.copernic.demo.controller;

import java.security.Principal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import cat.copernic.demo.entities.Client;
import cat.copernic.demo.entities.Reserva;
import cat.copernic.demo.entities.Usuari;
import cat.copernic.demo.entities.Vehicle;
import cat.copernic.demo.service.AgentService;
import cat.copernic.demo.service.ClientService;
import cat.copernic.demo.service.LocalitzacioService;
import cat.copernic.demo.service.ReservaService;
import cat.copernic.demo.service.UsuariService;
import cat.copernic.demo.service.VehicleService;

@Controller
public class ReservaController {

    private final ReservaService reservaService;
    private final ClientService clientService;
    private final LocalitzacioService localitzacioService;
    private final UsuariService usuariService;
    private final VehicleService vehicleService;

    public ReservaController(UsuariService usuariService, ReservaService reservaService, 
                           ClientService clientService, LocalitzacioService localitzacioService, VehicleService vehicleService) {
                           

        this.reservaService = reservaService;
        this.clientService = clientService;
        this.localitzacioService = localitzacioService;
        this.usuariService = usuariService;
        this.vehicleService = vehicleService;
    }

    /**
     * Mostra la pàgina de gestió de reserves
     * @param model
     * @return la vista de gestió de reserves
     */
    @GetMapping("/gestioReserves")
    public String mostrarReserves(Model model) {
        
        model.addAttribute("reserves", reservaService.findAll());
        model.addAttribute("clients", clientService.obtenirTotsElsClients());
        model.addAttribute("vehicles", vehicleService.llistarVehicles());
        return "Reserves/GestioReservesAdmin";  // nombre del template sin .html
    }
    /**
     * Correspon a la barra de cerca, filtra les reserves segons els paràmetres proporcionats
     * @param idReserva
     * @param emailClient
     * @param matriculaVehicle
     * @param model
     * @return
     */
    @GetMapping("/gestioReserves/buscarReserves")
    public String mostrarReserves(
            @RequestParam(required = false) String idReserva,
            @RequestParam(required = false) String emailClient,
            @RequestParam(required = false) String matriculaVehicle,
            Model model) {
                System.out.println("🔎 FILTRES REBUTS:");
                System.out.println("idReserva = " + idReserva);
                System.out.println("emailClient = " + emailClient);
                System.out.println("matricula = " + matriculaVehicle);
                    
         try {
             List<Reserva> reservesFiltrades = reservaService.filtrarReserves(idReserva, emailClient, matriculaVehicle);
            model.addAttribute("reserves", reservesFiltrades);
            model.addAttribute("novaReserva", new Reserva());
        }
        catch (IllegalArgumentException e) {
            model.addAttribute("reserves", new ArrayList<>());
            model.addAttribute("error", e.getMessage());
            model.addAttribute("novaReserva",new Reserva());
        }

        return "Reserves/GestioReservesAdmin";
    }

    /**
     * 
     * @param reserva
     * @param principal permet accedir a l'usuari autenticat
     * @param model
     * @return
     */
    @PostMapping("/reserves/afegir")
    public String crearReserva(@ModelAttribute Reserva reserva, Principal principal, Model model) {
        try {
            reservaService.crearReserva(reserva, principal.getName());
            model.addAttribute("success", "Reserva creada correctament!");
        } catch (RuntimeException e) {
            model.addAttribute("error", "Error al crear la reserva: " + e.getMessage());
        }
        return "redirect:/"; // o a la página de vehicles
    }

    @PostMapping("/reserves/editar")
    public String editarReserva(@ModelAttribute Reserva reserva) {
        reservaService.editarReserva(reserva);
        return "redirect:/gestioReserves"; // volver al listado
    }
}
