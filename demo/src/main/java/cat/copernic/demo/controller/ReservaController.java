package cat.copernic.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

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
    @GetMapping("/gestioReserves")
    public String mostrarReserves(Model model) {
        
        model.addAttribute("reserves", reservaService.findAll());
        model.addAttribute("clients", clientService.obtenirTotsElsClients());
        model.addAttribute("vehicles", vehicleService.llistarVehicles());
        return "Reserves/GestioReservesAdmin";  // nombre del template sin .html
    }

}
