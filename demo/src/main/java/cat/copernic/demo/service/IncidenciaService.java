package cat.copernic.demo.service;

import org.springframework.stereotype.Service;

import cat.copernic.demo.entities.DocumentacioIncidenciaNoSQL;
import cat.copernic.demo.entities.Incidencia;
import cat.copernic.demo.entities.Vehicle;
import cat.copernic.demo.repository.DocumentacioIncidenciaRepositoryNoSQL;
import cat.copernic.demo.repository.IncidenciaRepository;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class IncidenciaService {

    private final IncidenciaRepository incidenciaRepository;
    private final DocumentacioIncidenciaRepositoryNoSQL documentacioRepo;

    public IncidenciaService(IncidenciaRepository incidenciaRepository, DocumentacioIncidenciaRepositoryNoSQL documentacioRepo) {
        this.incidenciaRepository = incidenciaRepository;
        this.documentacioRepo = documentacioRepo;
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

    public void archivarIncidencia(Long id, byte[] foto) {
    // 1. Busquem la incidència activa a MySQL
    Incidencia sqlInc = incidenciaRepository.findById(id).orElse(null);
    
    if (sqlInc != null) {
        // 2. Creem el document per a MongoDB
        DocumentacioIncidenciaNoSQL arxiu = new DocumentacioIncidenciaNoSQL();
        arxiu.setOriginalId(sqlInc.getId());
        arxiu.setMatricula(sqlInc.getVehicle().getMatricula());
        arxiu.setDescripcio(sqlInc.getDescripcio());
        arxiu.setCost(sqlInc.getCost());
        arxiu.setDataInici(sqlInc.getDataInici());
        arxiu.setDataFi(java.time.LocalDateTime.now());
        arxiu.setFotoDesperfecte(foto); // Guardem la imatge en binari

        // 3. Guardem a MongoDB
        documentacioRepo.save(arxiu);

        // 4. Eliminem de MySQL perquè ja no estigui "activa"
        incidenciaRepository.delete(sqlInc);
        }
    }

public void archivarIncidencia(Long id) {
    // 1. Buscamos la incidencia en MySQL
    Incidencia sqlInc = incidenciaRepository.findById(id).orElse(null);
    
    if (sqlInc != null) {
        // 2. Creamos el documento para MongoDB
        DocumentacioIncidenciaNoSQL arxiu = new DocumentacioIncidenciaNoSQL();
        arxiu.setOriginalId(sqlInc.getId());
        arxiu.setMatricula(sqlInc.getVehicle().getMatricula());
        arxiu.setDescripcio(sqlInc.getDescripcio());
        arxiu.setCost(sqlInc.getCost());
        arxiu.setDataInici(sqlInc.getDataInici());
        arxiu.setDataFi(java.time.LocalDateTime.now());
        
        // 3. ¡IMPORTANTE! Pillamos la foto que ya existe en MySQL y la metemos en el archivo
        arxiu.setFotoDesperfecte(sqlInc.getFoto()); 

        // 4. Guardamos en Mongo y borramos de MySQL
        documentacioRepo.save(arxiu);
        incidenciaRepository.delete(sqlInc);
        }
    }
}
