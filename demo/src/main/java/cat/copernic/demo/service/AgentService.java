package cat.copernic.demo.service;

import cat.copernic.demo.entities.Agent;
import cat.copernic.demo.entities.Localitzacio;
import cat.copernic.demo.repository.AgentRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AgentService {

    // ------------------------ SERVICE ------------------------
    private final AgentRepository agentRepository;
    private final LocalitzacioService localitzacioService;

    public AgentService(AgentRepository agentRepository, LocalitzacioService localitzacioService) {
        this.agentRepository = agentRepository;
        this.localitzacioService = localitzacioService;
    }

    // ------------------------ RF10: ALTA D'AGENT: GUARDAR UN NOU AGENT I ASSIGNAR LOCALITZACIÓ AMB VALIDACIÓ ------------------------
    public Optional<String> saveAgent(Agent agent, String codiPostalLocalitzacio) {

        // 1. Comprovar DNI duplicat
        if(agentRepository.existsByDni(agent.getDni())) {
            throw new IllegalArgumentException("Ja existeix un agent amb aquest DNI");
        }

        // 2. Comprovar Email duplicat
        if(agentRepository.existsByEmail(agent.getEmail())) {
            throw new IllegalArgumentException("Ja existeix un agent amb aquest email");
        }
        
        // 3. Assignar foto placeholder si no en té
        if (agent.getFoto() == null) {
            agent.setFoto(new byte[0]);
        }

        // 4. Guardar agent sense localització primer
        agent.setLocalitzacio(null);
        Agent saveAgent = agentRepository.save(agent);

        // 5. Assignar localització si n'hi ha
        if (codiPostalLocalitzacio != null && !codiPostalLocalitzacio.isBlank()) {
            Localitzacio loc = localitzacioService.buscarPerId(codiPostalLocalitzacio);
            if (loc != null) {
                saveAgent.setLocalitzacio(loc);
                loc.setAgent(saveAgent);
            }
        }

        return Optional.empty();
    }
    

    // ------------------------ RF11: BAIXA D'AGENT: ELIMINAR UN AGENT PER DNI ------------------------
    public void deleteAgentByDni(String dni) {
        agentRepository.findByDni(dni).ifPresent(agent -> {
            
            // Desenllaçar localització abans d'eliminar
            if (agent.getLocalitzacio() != null) {
                agent.getLocalitzacio().setAgent(null);
            }
            
            agentRepository.delete(agent);
        });
    }


    // ------------------------ ACTUALITZAR DADES D'UN AGENT ------------------------
    public void updateAgent(String dni, Agent agentData, String codiPostalLocalitzacio) {
        agentRepository.findByDni(dni).ifPresent(agent -> {
            
            // Actualitzar dades bàsiques
            agent.setNom(agentData.getNom());
            agent.setEmail(agentData.getEmail());
            agent.setRol(agentData.getRol());
            
            if (agentData.getPassword() != null && !agentData.getPassword().isBlank()) {
                agent.setPassword(agentData.getPassword());
            }

            // Gestionar localització
            if (codiPostalLocalitzacio != null) {
                // Desenllaçar localització actual
                if (agent.getLocalitzacio() != null) {
                    agent.getLocalitzacio().setAgent(null);
                }
                
                // Assignar nova localització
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


    // ------------------------ RF14: BUSCAR AGENT PER: OBTENIR TOTS ELS AGENTS ------------------------
    public List<Agent> findAllAgents() {
        return agentRepository.findAll();
    }


    // ------------------------ OBTENIR AGENTS FILTRANT PER DNI ------------------------
    public List<Agent> findAgentsByDni(String dni) {
        if (dni == null || dni.isBlank()) {
            return agentRepository.findAll();
        }
        return agentRepository.findByDniContaining(dni);
    }
}