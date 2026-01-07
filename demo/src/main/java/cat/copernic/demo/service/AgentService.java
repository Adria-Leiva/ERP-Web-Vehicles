package cat.copernic.demo.service;

import cat.copernic.demo.entities.Agent;
import cat.copernic.demo.repository.AgentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AgentService {

    private final AgentRepository agentRepository;

    public AgentService(AgentRepository agentRepository) {
        this.agentRepository = agentRepository;
    }

    // RF10: Alta d'Agent
    public Agent saveAgent(Agent agent) {
        return agentRepository.save(agent);
    }

    // RF11: Baixa d'agent
    public void deleteAgentByDni(String DNI) {
        agentRepository.findByDNI(DNI)
                       .ifPresent(agentRepository::delete);
    }

    // RF12: Modificació d'agent
    public void updateAgent(String DNI, Agent agentData) {
        agentRepository.findByDNI(DNI).ifPresent(agent -> {
            agent.setNom(agentData.getNom());
            agent.setEmail(agentData.getEmail());
            agent.setRolAgent(agentData.getRolAgent());
            
            // Actualiza la contraseña solo si no está vacía
            if (agentData.getPassword() != null && !agentData.getPassword().isBlank()) {
                agent.setPassword(agentData.getPassword());
            }

            agentRepository.save(agent);
        });
    }

    // RF14: Buscar agent per DNI
    public List<Agent> findAllAgents() { // Llistar tots els agents
        return agentRepository.findAll();
    }

    public List<Agent> findAgentsByDni(String dni) { // Llistar agents filtrant per DNI
        
        if (dni == null || dni.isBlank()) {
            return agentRepository.findAll();
        }
        return agentRepository.findByDNIContaining(dni);
    }
}