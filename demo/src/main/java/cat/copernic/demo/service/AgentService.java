package cat.copernic.demo.service;

import cat.copernic.demo.entities.Agent;
import cat.copernic.demo.entities.Localitzacio;
import cat.copernic.demo.entities.Usuari;
import cat.copernic.demo.repository.AgentRepository;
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
    public Agent saveAgent(Agent agent, String codiPostalLocalitzacio) {
        //aquesta linea inferior es temporal fins que s'implementi la pujada de fotos
        agent.setFoto(new byte[0]);

        if (codiPostalLocalitzacio != null && !codiPostalLocalitzacio.isBlank()) {
            Localitzacio loc = localitzacioService.buscarPerId(codiPostalLocalitzacio);
            
            if (loc != null) {
                agent.setLocalitzacio(loc);
                loc.setAgent(agent);
            }
        }
        return agentRepository.save(agent);
    }

    // RF11: Baixa d'agent
    public void deleteAgentByDni(String dni) {
        agentRepository.findByDni(dni)
                       .ifPresent(agentRepository::delete);
    }

    // RF12: Modificació d'agent
    public void updateAgent(String dni, Agent agentData) {
        agentRepository.findByDni(dni).ifPresent(agent -> {
            // Actualizo los datos básicos del agente
            agent.setNom(agentData.getNom());
            agent.setEmail(agentData.getEmail());
            agent.setRol(agentData.getRol());   // <-- ahora sí usamos el rol del formulario
            
            // Actualiza la contraseña solo si no está vacía
            if (agentData.getPassword() != null && !agentData.getPassword().isBlank()) {
                agent.setPassword(agentData.getPassword());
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