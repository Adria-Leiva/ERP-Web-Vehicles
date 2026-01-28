package cat.copernic.demo.service;

import cat.copernic.demo.entities.Agent;
import cat.copernic.demo.entities.Localitzacio;
import cat.copernic.demo.entities.Usuari;
import cat.copernic.demo.repository.AgentRepository;
import cat.copernic.demo.repository.UsuariRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AgentService {

    private final AgentRepository agentRepository;
    private final LocalitzacioService localitzacioService;
    private final UsuariRepository usuariRepository;
    private final PasswordEncoder passwordEncoder;

    public AgentService(AgentRepository agentRepository, LocalitzacioService localitzacioService,
                        UsuariRepository usuariRepository, PasswordEncoder passwordEncoder) {
                            
        this.agentRepository = agentRepository;
        this.localitzacioService = localitzacioService;
        this.usuariRepository = usuariRepository;
        this.passwordEncoder = passwordEncoder;
    }


    // ------------------------ RF10. ALTA D'AGENT: GUARDAR UN NOU AGENT I ASSIGNAR LOCALITZACIÓ AMB VALIDACIÓ ------------------------

    public Optional<String> saveAgent(Agent agent, String codiPostalLocalitzacio) {

        StringBuilder errores = new StringBuilder();

        // Validar DNI duplicat
        if (usuariRepository.existsByDni(agent.getDni())) {
            errores.append("Ja existeix un usuari amb aquest DNI. ");
        }

        // Validar email duplicat
        if (usuariRepository.existsByEmail(agent.getEmail())) {
            errores.append("Ja existeix un usuari amb aquest email. ");
        }

        // Si hi ha errors, retornar-los com a missatge
        if (errores.length() > 0) {
            return Optional.of(errores.toString().trim());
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


    // ------------------------ RF11. BAIXA D'AGENT: ELIMINAR UN AGENT PER DNI ------------------------
    public void deleteAgentByDni(String dni) {
        List<Agent> agents = agentRepository.findByDni(dni);
        Agent agent = agents.isEmpty() ? null : agents.get(0);
        
        if (agent == null) return;

        // Desenllaçar localització
        Localitzacio loc = agent.getLocalitzacio();
        if (loc != null) {
            loc.setAgent(null);
            localitzacioService.guardar(loc, null);
            agent.setLocalitzacio(null);
        }

        agentRepository.delete(agent);
    }


    // ------------------------ RF12. MODIFICACIÓ D’AGENT: ACTUALITZAR DADES D'UN AGENT ------------------------
    public void updateAgent(String dni, Agent agentData, String codiPostalLocalitzacio) throws Exception {
        // Busco l'agent original per assegurar-me que existeix
        Agent agent = agentRepository.findByDni(dni).stream().findFirst()
                .orElseThrow(() -> new Exception("Agent no trobat"));

        // Valido si el nou email ja el fa servir algú altre (que no sigui jo mateix)
        Optional<Usuari> userConEmail = usuariRepository.findByEmail(agentData.getEmail());
        if (userConEmail.isPresent() && !userConEmail.get().getDni().equals(dni)) {
            throw new Exception("L'email ja està registrat per un altre usuari");
        }

        // Actualitzo les dades bàsiques
        agent.setNom(agentData.getNom());
        agent.setEmail(agentData.getEmail());
        agent.setRol(agentData.getRol());
        
        if (agentData.getPassword() != null && !agentData.getPassword().isBlank()) {
            agent.setPassword(passwordEncoder.encode(agentData.getPassword()));
        }

        // Gestiono la localització: primer desvinculo l'antiga
        Localitzacio locAntiga = agent.getLocalitzacio();
        if (locAntiga != null) {
            locAntiga.setAgent(null);
            localitzacioService.guardar(locAntiga, null);
            agent.setLocalitzacio(null);
        }

        // Vinculo la nova si n'hi ha
        if (codiPostalLocalitzacio != null && !codiPostalLocalitzacio.isBlank()) {
            Localitzacio newLoc = localitzacioService.buscarPerId(codiPostalLocalitzacio);
            if (newLoc != null) {
                agent.setLocalitzacio(newLoc);
                newLoc.setAgent(agent);
            }
        }

        agentRepository.save(agent);
    }


    // ------------------------ RF14. BUSCAR AGENT PER: OBTENIR TOTS ELS AGENTS ------------------------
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