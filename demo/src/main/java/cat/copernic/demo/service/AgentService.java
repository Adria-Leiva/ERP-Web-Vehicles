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

        // Validar DNI duplicat (taula usuaris)
        if (usuariRepository.existsByDni(agent.getDni())) {
            return Optional.of("Ja existeix un usuari amb aquest DNI");
        }

        // Validar email duplicat
        if (agent.getEmail() != null && usuariRepository.existsByEmail(agent.getEmail())) {
            return Optional.of("Ja existeix un usuari amb aquest email");
        }

        // Validar telèfon duplicat
        if (agent.getTelefon() != null && usuariRepository.existsByTelefon(agent.getTelefon())) {
            return Optional.of("Ja existeix un usuari amb aquest telèfon");
        }

        // Assignar foto per defecte
        if (agent.getFoto() == null) {
            agent.setFoto(new byte[0]);
        }

        // Codificar contrasenya
        agent.setPassword(passwordEncoder.encode(agent.getPassword()));

        // Guardar agent (sense localització encara)
        Agent savedAgent = agentRepository.save(agent);

        // Assignar localització si s'ha indicat
        if (codiPostalLocalitzacio != null && !codiPostalLocalitzacio.isBlank()) {
            Localitzacio localitzacio = localitzacioService.buscarPerId(codiPostalLocalitzacio);
            if (localitzacio != null) {
                savedAgent.setLocalitzacio(localitzacio);
                localitzacio.setAgent(savedAgent);
            }
        }

        return Optional.empty();
    }
 
    

    // ------------------------ RF11: BAIXA D'AGENT: ELIMINAR UN AGENT PER DNI ------------------------
    public void deleteAgentByDni(String dni) {
        Agent agent = agentRepository.findByDni(dni).orElse(null);
        if (agent == null) return;

        // Desenllaçar localització
        if (agent.getLocalitzacio() != null) {
            agent.getLocalitzacio().setAgent(null);
            agent.setLocalitzacio(null);
        }

        agentRepository.delete(agent);
    }   


    // ------------------------ ACTUALITZAR DADES D'UN AGENT ------------------------
    public void updateAgent(String dni, Agent agentData, String codiPostalLocalitzacio) {
        List<Agent> agents = agentRepository.findByDni(dni);
        if (agents.isEmpty()) return;

        Agent agent = agents.get(0); // Agafem el primer agent trobat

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
            } 
            else {
                agent.setLocalitzacio(null);
            }
        }

        agentRepository.save(agent);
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