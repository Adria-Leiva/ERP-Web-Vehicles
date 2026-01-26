package cat.copernic.demo.service;

import cat.copernic.demo.entities.Agent;
import cat.copernic.demo.entities.Localitzacio;
import cat.copernic.demo.repository.AgentRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgentService {

    // ------------------------ SERVICE ------------------------
    private final AgentRepository agentRepository;
    private final LocalitzacioService localitzacioService;

    public AgentService(AgentRepository agentRepository, LocalitzacioService localitzacioService) {
        this.agentRepository = agentRepository;
        this.localitzacioService = localitzacioService;
    }

    // ------------------------ RF10: ALTA D'AGENT: GUARDAR UN NOU AGENT I ASSIGNAR LOCALITZACIÓ ------------------------
    public Agent saveAgent(Agent agent, String codiPostalLocalitzacio) {

        // 1. Assignar foto placeholder
        if (agent.getFoto() == null) {
            agent.setFoto(new byte[0]);
        }


        // 2. Evitar errors Hibernate anul·lant la localització abans de salvar
        agent.setLocalitzacio(null); 

        // 3. Guardar agent a la base de dades
        Agent savedAgent = agentRepository.save(agent);

        // 4. Assignar localització existent si s'ha seleccionat
        if (codiPostalLocalitzacio != null && !codiPostalLocalitzacio.isBlank()) {
            Localitzacio localitzacio = localitzacioService.buscarPerId(codiPostalLocalitzacio);
            
            if (localitzacio != null) {
                localitzacio.setAgent(savedAgent);
            }
        }
        
        return savedAgent;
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