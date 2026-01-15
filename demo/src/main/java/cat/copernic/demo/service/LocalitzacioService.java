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

public void guardar(Localitzacio loc, String agentId) {
    // 1. Find the agent first
    Agent agent = agentRepository.findById(agentId)
            .orElseThrow(() -> new RuntimeException("Agent no trobat"));

    // 2. Check if this CodiPostal already exists in the garage
    Localitzacio existent = localitzacioRepository.findById(loc.getCodiPostal()).orElse(null);

    if (existent != null) {
        // It's an EDIT! We copy the new info over to the record already in the DB
        existent.setNom(loc.getNom());
        existent.setAdreca(loc.getAdreca());
        existent.setLatitud(loc.getLatitud());
        existent.setLongitud(loc.getLongitud());
        existent.setAgents(agent);
        
        // If you added the 'disponible' field earlier, add this too:
        // existent.setDisponible(loc.getDisponible());

        localitzacioRepository.save(existent);
    } else {
        // It's a brand NEW location
        loc.setAgents(agent);
        localitzacioRepository.save(loc);
    }
}

}
