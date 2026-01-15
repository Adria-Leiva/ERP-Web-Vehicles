package cat.copernic.demo.service;

import cat.copernic.demo.entities.Agent;
import cat.copernic.demo.entities.Client;
import cat.copernic.demo.entities.Reserva;
import cat.copernic.demo.entities.Usuari;
import cat.copernic.demo.entities.Vehicle;
import cat.copernic.demo.repository.ClientRepository;
import cat.copernic.demo.repository.ReservaRepository;
import cat.copernic.demo.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class ClientService {

    private final ClientRepository clientRepository;
    private final VehicleRepository vehicleRepository;
    private final ReservaRepository reservaRepository;

    public ClientService(ClientRepository clientRepository,
                         VehicleRepository vehicleRepository,
                         ReservaRepository reservaRepository) {
        this.clientRepository = clientRepository;
        this.vehicleRepository = vehicleRepository;
        this.reservaRepository = reservaRepository;
    }
    //Obtenir tots els clients, tan si estan valdiats com si no
    public List<Client> obtenirTotsElsClients() {
        return clientRepository.findTotsClients();
    }

    public Optional<Client> obtenirClientPerDni(String dni) {
    return clientRepository.findByDni(dni);
}

    // Veure catàleg de vehicles
    public List<Vehicle> veureCataleg() {
        return vehicleRepository.findAll();
    }

    // Crear una reserva per a un client
    // !! reserva.setUsuari(client); encara no esta implementat en el service de reserva
    public Reserva crearReserva(String dniClient, Reserva reserva) {
        Optional<Client> client = clientRepository.findByDni(dniClient);
        if (client != null) {
            //reserva.setUsuari(client);
            return reservaRepository.save(reserva);
        }
        return null;
    }

    // Cancel·lar reserva
    /* Els metodes cridats del repositori del client encara no estan implementats
    public void anularReserva(String dniClient, Long reservaId) {
        Reserva reserva = reservaRepository.findById(reservaId).orElse(null);
        if (reserva != null && reserva.getUsuari().getDni().equals(dniClient)) {
            reserva.setAnulada(true);
            reservaRepository.save(reserva);
        }
    }
        */

    // Obtenir totes les reserves d'un client
    /* dona error de que getReserves no tolera Client optional
    public Set<Reserva> getReserves(String dniClient) {
        Optional<Client> client = clientRepository.findByDni(dniClient);
        return client != null ? client.getReserves() : null;
    }*/

    public Client saveClient(Client client) {
        if (client.getFoto() == null ) {
       client.setFoto(new byte[0]);
    }
        return clientRepository.save(client);
    }

    public void deleteClientByDni(String dni) {
        clientRepository.findByDni(dni)
                       .ifPresent(clientRepository::delete);
    }

    public void updateClient(String DNI, Client clientData) {
        clientRepository.findByDni(DNI).ifPresent(client -> {
            // Actualitzo les meves dades bàsiques
            client.setNom(clientData.getNom());
            client.setEmail(clientData.getEmail());
            
            // El rol ara és un Enum, no un String
            if (clientData.getRol() != null) {
                client.setRol(clientData.getRol());
            }
            
            // Només canvio la meva contrasenya si s'ha omplert el camp
            if (clientData.getPassword() != null && !clientData.getPassword().isBlank()) {
                client.setPassword(clientData.getPassword());
            }

            // Evito nuls en camps obligatoris
            if (client.getNom() == null) client.setNom("");
            if (client.getFoto() == null) client.setFoto(new byte[0]);

            clientRepository.save(client);
        });
    }

    //Aquesta funcio es cridada en el moment de validar un client des de l'AgentController
    public void validarClient(String dni) {
        clientRepository.findByDni(dni).ifPresent(client -> {
            client.setRol(Usuari.Rol.CLIENT); // 1. Assignem rol de CLIENT ja registrat
            
            if (client.getNom() == null) client.setNom("");// 2. Blindem camps obligatoris que podrien estar nuls
            
            // Comprovació temporal fins que tractem la foto en el formulari
            if (client.getFoto() == null) client.setFoto(new byte[0]);
            
            clientRepository.save(client); // 3. Guardem
        });
    }
    
    public void eliminarClient(String dni) {
        // Buscamos si existe antes de borrar
        if (clientRepository.existsById(dni)) {
            clientRepository.deleteById(dni);
            System.out.println("LOG: Client amb DNI " + dni + " eliminat.");
        }
    }

}