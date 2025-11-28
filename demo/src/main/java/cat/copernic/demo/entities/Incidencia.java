package cat.copernic.demo.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Incidencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descripcio;
    private LocalDateTime inici;
    private LocalDateTime fi;
    private boolean tancada;

    @ManyToOne
    private Usuari usuari;  // agent o usuari que obre o tracta la incidència

    @ManyToOne
    private Vehicle vehicle;

    public Incidencia() {} // constructor necessari per JPA

    // GETTERS & SETTERS
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDescripcio() { return descripcio; }
    public void setDescripcio(String descripcio) { this.descripcio = descripcio; }

    public LocalDateTime getInici() { return inici; }
    public void setInici(LocalDateTime inici) { this.inici = inici; }

    public LocalDateTime getFi() { return fi; }
    public void setFi(LocalDateTime fi) { this.fi = fi; }

    public boolean isTancada() { return tancada; }
    public void setTancada(boolean tancada) { this.tancada = tancada; }

    public Usuari getUsuari() { return usuari; }
    public void setUsuari(Usuari usuari) { this.usuari = usuari; }

    public Vehicle getVehicle() { return vehicle; }
    public void setVehicle(Vehicle vehicle) { this.vehicle = vehicle; }
}

