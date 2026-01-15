package cat.copernic.demo.service;

import cat.copernic.demo.entities.Agent;
import cat.copernic.demo.entities.Localitzacio;
import cat.copernic.demo.repository.AgentRepository;
import cat.copernic.demo.repository.LocalitzacioRepository;
import org.springframework.stereotype.Service;

@Service
public class LocalitzacioService {

    private final LocalitzacioRepository localitzacioRepository;
    private final AgentRepository agentRepository;

    public LocalitzacioService(LocalitzacioRepository localitzacioRepository, AgentRepository agentRepository) {
        this.localitzacioRepository = localitzacioRepository;
        this.agentRepository = agentRepository;
    }

    public void guardar(Localitzacio loc, String agentId) {
        Agent agent = agentRepository.findById(agentId).orElseThrow();
        loc.setAgent(agent);
        localitzacioRepository.save(loc);
    }
}
