package cat.copernic.demo.service;

import org.springframework.stereotype.Service;
import cat.copernic.demo.entities.Incidencia;
import cat.copernic.demo.entities.Vehicle;
import cat.copernic.demo.repository.IncidenciaRepository;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class IncidenciaService {

    private final IncidenciaRepository incidenciaRepository;

    public IncidenciaService(IncidenciaRepository incidenciaRepository) {
        this.incidenciaRepository = incidenciaRepository;
    }

    public List<Incidencia> findAll() {
        return incidenciaRepository.findAll();
    }

    // ¡ESTE ES EL MÉTODO QUE TE FALTABA! 
    public Incidencia save(Incidencia incidencia) {
        return incidenciaRepository.save(incidencia);
    }

    public void registrarNovaIncidencia(Incidencia incidencia, Vehicle vehicle) {
        incidencia.setVehicle(vehicle);
        incidencia.setDataInici(LocalDateTime.now());
        incidencia.setEstat("OBERTA");
        incidenciaRepository.save(incidencia);
    }

    public List<Incidencia> findByVehicle(Vehicle vehicle) {
        return incidenciaRepository.findByVehicle(vehicle);
    }

    public void tancarIncidencia(Long id) {
        Incidencia i = incidenciaRepository.findById(id).orElse(null);
        if (i != null) {
            i.setEstat("TANCADA");
            i.setDataFi(LocalDateTime.now());
            incidenciaRepository.save(i);
        }
    }

    public Incidencia findById(Long id) {
        return incidenciaRepository.findById(id).orElse(null);
    }

    public void delete(Long id) {
        incidenciaRepository.deleteById(id);
    }
}
