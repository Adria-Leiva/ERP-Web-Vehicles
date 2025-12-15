package cat.copernic.demo.service;

import cat.copernic.demo.entities.Agent;
import cat.copernic.demo.entities.Reserva;
import cat.copernic.demo.entities.Vehicle;
import cat.copernic.demo.repository.AgentRepository;
import cat.copernic.demo.repository.ReservaRepository;
import cat.copernic.demo.repository.VehicleRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AgentService {

    private final AgentRepository agentRepository;
    //private final VehicleRepository vehicleRepository;
    //private final ReservaRepository reservaRepository;
    

    public AgentService(AgentRepository agentRepository) {
        this.agentRepository = agentRepository;
    }

    //------------------------------------ REQUISITS FUNCIONALS (RF) ------------------------------------
    /** 
     *=====================================
     *         RF10: Alta d'Agent          
     *=====================================
     *
     * Guarda un nou agent a la base de dades.
     * @param agent L'objecte Agent que vull guardar.
     */

    public void saveAgent(Agent agent) {
        agentRepository.save(agent); // Desa una nova entitat Agent
    }
    
    // ------------------------------------
    // RF11: Baixa d'agent
    // ------------------------------------

    /**
     * Elimina un agent pel seu DNI.
     * @param dni DNI de l'agent a eliminar.
     */
    public void deleteAgentByDni(String dni) {
        // Vull eliminar l'agent mitjançant la cerca pel seu DNI.
        agentRepository.findByDni(dni).ifPresent(agentRepository::delete);
    }

    // ------------------------------------
    // RF12: Modificació d'agent
    // ------------------------------------
    
    /**
     * Actualitza la informació d'un agent existent.
     * @param dni DNI de l'agent a actualitzar.
     * @param agentData Les noves dades de l'agent.
     */
    public void updateAgent(String dni, Agent agentData) {
        // Primer, vull comprovar si l'agent existeix pel seu DNI per poder-lo modificar.
        agentRepository.findByDni(dni).ifPresent(agent -> {
            // Actualitzo el rol i qualsevol altra dada modificable (assumint que el DNI és inmutable).
            agent.setRolAgent(agentData.getRolAgent());
            // Afegeix més camps a actualitzar si cal (heretats d'Usuari)
            
            // Finalment, vull guardar els canvis de la modificació.
            agentRepository.save(agent);
        });
    }

    // ------------------------------------
    // RF13: Llistar agents
    // ------------------------------------

    /**
     * Recupera una llista de tots els agents.
     * @return Una llista d'objectes Agent.
     */
    public List<Agent> findAllAgents() {
        // Vull recuperar tots els agents de la base de dades per llistar-los.
        return agentRepository.findAll();
    }
    
    // ------------------------------------
    // RF14: Buscar agent per DNI
    // ------------------------------------
    
    /* Mètode pendent d'implementar al servei */
    
    // ------------------------------------
    // RF15: Consulta d’un agent
    // ------------------------------------

    /* Mètode pendent d'implementar al servei */








    /*

    }

    
    // Retorna una llista de tots els Agents
    public List<Agent> findAllAgents() {
        return agentRepository.findAll();
    }
    
    
    // Actualitza les dades d'un Agent existent usant el DNI
    public Agent updateAgent(String dni, Agent agentDetails) {
        // Cerca l'Agent per DNI (requereix mètode findByDni al Repositori)
        Optional<Agent> agentOptional = agentRepository.findByDni(dni); 
        
        if (agentOptional.isPresent()) {
            Agent agent = agentOptional.get();
            // Assigna les noves dades als camps
            agent.setNom(agentDetails.getNom());
            agent.setCognoms(agentDetails.getCognoms());
            agent.setEmail(agentDetails.getEmail());
            
            // Desa l'Agent actualitzat
            return agentRepository.save(agent);
        }
        return null; 
    }
    
    // Elimina un Agent usant el DNI
    public void deleteAgentByDni(String dni) {
        // Cerca l'Agent pel DNI per obtenir l'ID
        Optional<Agent> agentOptional = agentRepository.findByDni(dni);
        if (agentOptional.isPresent()) {
             // Si el troba, l'elimina usant l'ID (clau primària de l'entitat)
             agentRepository.deleteById(agentOptional.get().getDNI()); 
        }
    }*/
}
































    /* -----------------------------------------------------------------
     * GESTIÓ DE VEHICLES (CRUD)
     * ----------------------------------------------------------------- 
     
    // Retorna una llista de tots els Vehicles
    public List<Vehicle> llistarVehicles() {
        return vehicleRepository.findAll();
    }

    // Desa una nova entitat Vehicle
    public Vehicle crearVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    // Actualitza un Vehicle existent
    public Vehicle editarVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    // Elimina un Vehicle usant la matrícula
    public void eliminarVehicle(String matricula) {
        // Assumeix que la matrícula és la clau primària (ID)
        vehicleRepository.deleteById(matricula); 
    }

    
     -----------------------------------------------------------------
     * GESTIÓ DE RESERVES
     * -----------------------------------------------------------------

    // Retorna una llista de totes les Reserves
    public List<Reserva> llistarReserves() {
        return reservaRepository.findAll();
    }

    // Aprova una Reserva (setAnulada = false)
    public Reserva aprovarReserva(Long reservaId) {
        // Cerca la Reserva per ID
        Optional<Reserva> reservaOptional = reservaRepository.findById(reservaId);
        
        if (reservaOptional.isPresent()) {
            Reserva reserva = reservaOptional.get();
            reserva.setAnulada(false); // Canvia l'estat a No Anul·lada
            return reservaRepository.save(reserva);
        }
        return null;
    }

    // Rebutja una Reserva (setAnulada = true)
    public Reserva rebutjarReserva(Long reservaId) {
        // Cerca la Reserva per ID
        Optional<Reserva> reservaOptional = reservaRepository.findById(reservaId);
        
        if (reservaOptional.isPresent()) {
            Reserva reserva = reservaOptional.get();
            reserva.setAnulada(true); // Canvia l'estat a Anul·lada
            return reservaRepository.save(reserva);
        }
        return null;
    }
    */