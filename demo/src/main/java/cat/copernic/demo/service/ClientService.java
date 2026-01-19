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

    /* Esta a mitjes d'implementar mirar en conversa Gemini

    public List <Client> buscarClients(String nom, String dni) {
    // Si no hi ha filtres, tornem la llista sencera de clients (rol CLIENT o '')
    if ((nom == null || nom.isEmpty()) && (dni == null || dni.isEmpty())) {
        return clientRepository.findAll();
    }

    if(dni != null && !dni.isEmpty()) {
        Optional<Client> clientOpt = clientRepository.findByDni(dni);
        if(clientOpt.isPresent()) {
            return List.of(clientOpt.get());
        } else {
            return List.of(); // Retorna llista buida si no es troba cap client amb aquest DNI
        }
    } else {
        // Només filtre per nom
        return clientRepository.findAll().stream()
                .filter(client -> client.getNom() != null && client.getNom().toLowerCase().contains(nom.toLowerCase()))
                .toList();}
    }*/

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
        client.setNom(clientData.getNom());
        client.setEmail(clientData.getEmail());
        
        // IMPORTANTE: Solo actualizamos el rol si recibimos uno nuevo.
        // Si viene null (desde la modal), mantenemos el que ya tenía en la BD.
        if (clientData.getRol() != null ) {
            client.setRol(clientData.getRol());
        }
        
        // Actualiza la contraseña solo si no está vacía
        if (clientData.getPassword() != null && !clientData.getPassword().isBlank()) {
            client.setPassword(clientData.getPassword());
        }

        // Evitamos errores de SQL si estos campos son NOT NULL en BD
        if (client.getNom() == null) client.setNom("");
        if (client.getFoto() == null) client.setFoto(new byte[0]);

        clientRepository.save(client);
    });
}

    //Aquesta funcio es cridada en el moment de validar un client des de l'AgentController
    public void validarClient(String dni) {
    clientRepository.findByDni(dni).ifPresent(client -> {
        // 1. Assignem rol de CLIENT ja registrat
        client.setRol(Usuari.Rol.CLIENT);
        
        // 2. Blindamos campos obligatorios que podrían estar nulos
        if (client.getNom() == null) client.setNom("");

        //comprovacio temporal fins que tractem la foto en el formulari
        if (client.getFoto() == null) client.setFoto(new byte[0]);
        
        // 3. Guardamos
        clientRepository.save(client);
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