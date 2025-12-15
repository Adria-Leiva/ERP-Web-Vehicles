
package cat.copernic.demo.entities;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "localitzacions")
public class Localitzacio {

    @Id
    @Column(name = "codi_postal", nullable = false, unique = true)
    private String CodiPostal;

    @Column(name = "nom", nullable = false)
    private String nom;

    @Column(name = "adreca", nullable = false)
    private String adreca;

    @Column(name = "latitud", nullable = true)
    private Double latitud;

    @Column(name = "longitud", nullable = true)
    private Double longitud;

    // Una localització pot tenir molts vehicles
    @OneToMany(mappedBy = "localitzacio")
    private List<Vehicle> vehicles;

    // Una localització ha de tenir un agent assignat
    @OneToOne(optional = false)
    @JoinColumn(name = "agent_id")
    private Agent agent;

    public Localitzacio() {}

    public Localitzacio(String codiPostal, String nom, String adreca, Double latitud, Double longitud) {
        this.CodiPostal = codiPostal;
        this.nom = nom;
        this.adreca = adreca;
        this.latitud = latitud;
        this.longitud = longitud;
    }


    public String getCodiPostal() { return CodiPostal; }

    public void setCodiPostal(String codiPostal) { this.CodiPostal = codiPostal; }

    public String getNom() { return nom; }

    public void setNom(String nom) { this.nom = nom; }

    public String getAdreca() { return adreca; }

    public void setAdreca(String adreca) { this.adreca = adreca; }

    public Double getLatitud() { return latitud; }

    public void setLatitud(Double latitud) { this.latitud = latitud; }

    public Double getLongitud() { return longitud; }

    public void setLongitud(Double longitud) { this.longitud = longitud; }

    public List<Vehicle> getVehicles() { return vehicles; }

    public void setVehicles(List<Vehicle> vehicles) { this.vehicles = vehicles; }

    public Agent getAgent() { return agent; }
    public void setAgent(Agent agent) { this.agent = agent; }

}
 