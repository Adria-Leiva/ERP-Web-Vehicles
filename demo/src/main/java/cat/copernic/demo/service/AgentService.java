package cat.copernic.demo.service;

import cat.copernic.demo.entities.Agent;
import cat.copernic.demo.entities.Localitzacio;
import cat.copernic.demo.entities.Usuari;
import cat.copernic.demo.repository.AgentRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AgentService {

    private final AgentRepository agentRepository;
    private final LocalitzacioService localitzacioService;

    public AgentService(AgentRepository agentRepository, LocalitzacioService localitzacioService) {
        this.agentRepository = agentRepository;
        this.localitzacioService = localitzacioService;
    }

    // RF10: Alta d'Agent
    @Transactional
    public Agent saveAgent(Agent agent, String codiPostalLocalitzacio) {
        // 1. Setup the placeholder photo
        agent.setFoto(new byte[0]);

        // 2. THE FIX: Nullify the location inside the agent object first.
        // This prevents the "blank" location from the form from crashing Hibernate.
        agent.setLocalitzacio(null); 

        // 3. Save the agent (makes it "real" in the DB)
        Agent savedAgent = agentRepository.save(agent);

        // 4. Now link to the EXISTING location if one was selected
        if (codiPostalLocalitzacio != null && !codiPostalLocalitzacio.isBlank()) {
            Localitzacio loc = localitzacioService.buscarPerId(codiPostalLocalitzacio);
            
            if (loc != null) {
                // Since @Transactional is on, simply setting the agent here 
                // will update the database automatically when the method ends!
                loc.setAgent(savedAgent);
            }
        }
        
        return savedAgent;
    }

     // RF11: Baixa d'agent
    @Transactional // <--- Don't forget this!
    public void deleteAgentByDni(String dni) {
        agentRepository.findByDni(dni).ifPresent(agent -> {
            
            // THE FIX: If the agent is assigned to a location, unlink them first!
            if (agent.getLocalitzacio() != null) {
                agent.getLocalitzacio().setAgent(null);
            }
            
            // Now the database is happy to let the agent go
            agentRepository.delete(agent);
        });
    }


    @Transactional
    public void updateAgent(String dni, Agent agentData, String codiPostalLocalitzacio) {
        agentRepository.findByDni(dni).ifPresent(agent -> {
            // Actualizo los datos básicos del agente
            agent.setNom(agentData.getNom());
            agent.setEmail(agentData.getEmail());
            agent.setRol(agentData.getRol());
            
            if (agentData.getPassword() != null && !agentData.getPassword().isBlank()) {
                agent.setPassword(agentData.getPassword());
            }

            // Optional: Handle location update
            if (codiPostalLocalitzacio != null) {
                // Unlink current location if it exists
                if (agent.getLocalitzacio() != null) {
                    agent.getLocalitzacio().setAgent(null);
                }
                
                // Link to new one (if provided)
                if (!codiPostalLocalitzacio.isBlank()) {
                    Localitzacio newLoc = localitzacioService.buscarPerId(codiPostalLocalitzacio);
                    if (newLoc != null) {
                        agent.setLocalitzacio(newLoc);
                        newLoc.setAgent(agent);
                    }
                } else {
                    agent.setLocalitzacio(null);
                }
            }

            agentRepository.save(agent);
        });
    }

    // RF14: Buscar agent per dni
    public List<Agent> findAllAgents() { // Llistar tots els agents
        return agentRepository.findAll();
    }

    public List<Agent> findAgentsByDni(String dni) { // Llistar agents filtrant per dni
        
        if (dni == null || dni.isBlank()) {
            return agentRepository.findAll();
        }
        return agentRepository.findByDniContaining(dni);
    }
}