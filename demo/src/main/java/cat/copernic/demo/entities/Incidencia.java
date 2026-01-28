package cat.copernic.demo.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "incidencies") // nombre de la tabla en BD
public class Incidencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_incidencia")
    private Long id;

    @Column(name = "descripcio", nullable = false, length = 500)
    private String descripcio;

    @Column(name = "data_inici", nullable = false)
    private LocalDateTime dataInici;

    @Column(name = "data_fi")
    private LocalDateTime dataFi;

    @Column(name = "cost", columnDefinition = "DECIMAL(10,2)")
    private Double cost;

    @Column(name = "estat", nullable = false, length = 20)
    private String estat; // OBERTA / TANCADA

    @ManyToOne
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;

    @Column(name = "foto_desperfecte", columnDefinition = "LONGBLOB")
    private byte[] foto;

    public Incidencia() {}

    // Getters y Setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDescripcio() { return descripcio; }
    public void setDescripcio(String descripcio) { this.descripcio = descripcio; }

    public LocalDateTime getDataInici() { return dataInici; }
    public void setDataInici(LocalDateTime dataInici) { this.dataInici = dataInici; }

    public LocalDateTime getDataFi() { return dataFi; }
    public void setDataFi(LocalDateTime dataFi) { this.dataFi = dataFi; }

    public Double getCost() { return cost; }
    public void setCost(Double cost) { this.cost = cost; }

    public String getEstat() { return estat; }
    public void setEstat(String estat) { this.estat = estat; }

    public Vehicle getVehicle() { return vehicle; }
    public void setVehicle(Vehicle vehicle) { this.vehicle = vehicle; }

    public byte[] getFoto() { return foto; }
    public void setFoto(byte[] foto) { this.foto = foto; }
}
