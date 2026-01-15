package cat.copernic.demo.service;

import cat.copernic.demo.entities.Agent;
import cat.copernic.demo.entities.Localitzacio;
import cat.copernic.demo.repository.AgentRepository;
import cat.copernic.demo.repository.LocalitzacioRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LocalitzacioService {

    private final LocalitzacioRepository localitzacioRepository;
    private final AgentRepository agentRepository;

    public LocalitzacioService(LocalitzacioRepository localitzacioRepository, AgentRepository agentRepository) {
        this.localitzacioRepository = localitzacioRepository;
        this.agentRepository = agentRepository;
    }

    public List<Localitzacio> llistarTotes() {
        return localitzacioRepository.findAll();
    }

    public Localitzacio buscarPerId(String id) {
        return localitzacioRepository.findById(id).orElse(null);
    }

    public void actualitzarEstat(String id, boolean estat) {
        Localitzacio loc = localitzacioRepository.findById(id).orElse(null);
        if (loc != null) {
            loc.setDisponible(estat);
            localitzacioRepository.save(loc);
        }
    }

    public void guardar(Localitzacio loc, String agentIds) {
    Agent agent = agentRepository.findById(agentIds)
            .orElseThrow(() -> new RuntimeException("Agent no trobat"));
    
    loc.setAgent(agent);
    localitzacioRepository.save(loc);
    }
}
