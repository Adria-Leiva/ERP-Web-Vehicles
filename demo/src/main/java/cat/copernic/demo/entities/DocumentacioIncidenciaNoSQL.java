package cat.copernic.demo.entities;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document(collection = "arxiu_incidencies")
public class DocumentacioIncidenciaNoSQL {
    @Id
    private String id;
    private Long originalId;
    private String matricula;
    private String descripcio;
    private Double cost;
    private LocalDateTime dataInici;
    private LocalDateTime dataFi;
    private byte[] fotoDesperfecte; // Here is where the image lives!

    // Getters and Setters...
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public Long getOriginalId() {
        return originalId;
    }
    public void setOriginalId(Long originalId) {
        this.originalId = originalId;
    }
    public String getMatricula() {
        return matricula;
    }
    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
    public String getDescripcio() {
        return descripcio;
    }
    public void setDescripcio(String descripcio) {
        this.descripcio = descripcio;
    }
    public Double getCost() {
        return cost;
    }
    public void setCost(Double cost) {
        this.cost = cost;
    }
    public LocalDateTime getDataInici() {
        return dataInici;
    }
    public void setDataInici(LocalDateTime dataInici) {
        this.dataInici = dataInici;
    }
    public LocalDateTime getDataFi() {
        return dataFi;
    }
    public void setDataFi(LocalDateTime dataFi) {
        this.dataFi = dataFi;
    }
    public byte[] getFotoDesperfecte() {
        return fotoDesperfecte;
    }
    public void setFotoDesperfecte(byte[] fotoDesperfecte) {
        this.fotoDesperfecte = fotoDesperfecte;
    }
    
}
