package cat.copernic.demo.controller;

import cat.copernic.demo.entities.Reserva;
import cat.copernic.demo.entities.Vehicle;
import cat.copernic.demo.service.ClientService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    // Veure catàleg de vehicles
    @GetMapping("/vehicles")
    public List<Vehicle> veureCataleg() {
        return clientService.veureCataleg();
    }

    // Llistar totes les reserves del client
   /*Revisar .getReserves no tolera Optional Clients  @GetMapping("/{dni}/reserves")
    public Set<Reserva> getReserves(@PathVariable String dni) {
        return clientService.getReserves(dni);
    }*/

    // Crear una reserva
    @PostMapping("/{dni}/reserves")
    public Reserva crearReserva(@PathVariable String dni, @RequestBody Reserva reserva) {
        return clientService.crearReserva(dni, reserva);
    }

    // Anul·lar una reserva
    //Cal implementar metodes del repositori del client perque funcioni
    @DeleteMapping("/{dni}/reserves/{idReserva}")
    public void anularReserva(@PathVariable String dni, @PathVariable Long idReserva) {
        //clientService.anularReserva(dni, idReserva);
    }
}