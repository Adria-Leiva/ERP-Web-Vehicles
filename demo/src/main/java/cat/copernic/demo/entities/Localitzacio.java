package cat.copernic.demo.entities;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Localitzacio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long CodiPostal;

    private String nom;

    private String adreca;

    private Double latitud;

    private Double longitud;

    // Una localització pot tenir molts vehicles
    @OneToMany(mappedBy = "localitzacio")
    private List<Vehicle> vehicles;

    @OneToOne(optional = true)
    @JoinColumn(name = "agent_id")
    private Agent agent;

    public Localitzacio() {}

    public Localitzacio(String nom, String adreca, Double latitud, Double longitud) {
        this.nom = nom;
        this.adreca = adreca;
        this.latitud = latitud;
        this.longitud = longitud;
    }


    public Long getCodiPostal() { return CodiPostal; }

    public void setCodiPostal(Long codiPostal) { this.CodiPostal = codiPostal; }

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

}
