package cat.copernic.demo.service;

import cat.copernic.demo.entities.Agent;
import cat.copernic.demo.entities.Client;
import cat.copernic.demo.entities.Reserva;
import cat.copernic.demo.entities.Usuari;
import cat.copernic.demo.entities.Vehicle;
import cat.copernic.demo.repository.ClientRepository;
import cat.copernic.demo.repository.ReservaRepository;
import cat.copernic.demo.repository.UsuariRepository;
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
    private final UsuariRepository usuariRepository;

    public ClientService(ClientRepository clientRepository,
                         VehicleRepository vehicleRepository,
                         ReservaRepository reservaRepository,
                        UsuariRepository usuariRepository) {
        this.clientRepository = clientRepository;
        this.vehicleRepository = vehicleRepository;
        this.reservaRepository = reservaRepository;
        this.usuariRepository = usuariRepository;
    }
    //Obtenir tots els clients, tan si estan valdiats com si no
    public List<Client> obtenirTotsElsClients() {
        return clientRepository.findTotsClients();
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

    public Optional<String> saveClient(Client client) {

        if (client.getFoto() == null) {
            client.setFoto(new byte[0]);
        }

        if (usuariRepository.existsByDni(client.getDni())) {
            return Optional.of("Ja existeix un usuari amb aquest DNI");
        }

        if (usuariRepository.existsByEmail(client.getEmail())) {
            return Optional.of("Ja existeix un usuari amb aquest email");
        }

        if (usuariRepository.existsByTelefon(client.getTelefon())) {
            return Optional.of("Ja existeix un usuari amb aquest telèfon");
        }

        clientRepository.save(client);
        return Optional.empty(); // ✅ Todo correcto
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