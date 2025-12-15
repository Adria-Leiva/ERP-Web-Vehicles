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
    

    /** 
     *=====================================
     *         RF11: Baixa d'agent         
     *=====================================
     *
     * Elimina un agent pel seu DNI.
     * @param dni DNI de l'agent a eliminar.
     */

    public void deleteAgentByDni(String dni) {
        agentRepository.findByDni(dni).ifPresent(agentRepository::delete); // Eliminar l'agent mitjançant el seu DNI
    }


    /** 
     *=====================================
     *      RF12: Modificació d'agent      
     *=====================================
     *
     * Actualitza la informació d'un agent existent.
     * @param dni DNI de l'agent a actualitzar.
     * @param agentData Les noves dades de l'agent.
     */

    public void updateAgent(String dni, Agent agentData) {
        agentRepository.findByDni(dni).ifPresent(agent -> {     // Si l'agent existeix pel seu DNI, poder modificar-lo
            agent.setRolAgent(agentData.getRolAgent());         // S'actualitza el rol i qualsevol altra dada modificable (DNI inmutable)
            
            agentRepository.save(agent);
        });
    }


    /** 
     *======================================
     *         RF13: Llistar agents         
     *======================================
     *
     * Recupera una llista de tots els agents.
     * @return Una llista d'objectes Agent.
     */

    public List<Agent> findAllAgents() {
        return agentRepository.findAll(); // Retorna tots els agents llistats
    }





    /*
    //------------------------------------ GESTIÓ DE VEHICLES (CRUD) ------------------------------------
     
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


    //------------------------------------ GESTIÓ DE RESERVES ------------------------------------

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
}