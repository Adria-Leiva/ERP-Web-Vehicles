package cat.copernic.demo.entities;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Localitzacio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    private String adreca;

    private Double latitud;

    private Double longitud;

    // Una localització pot tenir molts vehicles
    @OneToMany(mappedBy = "localitzacio")
    private List<Vehicle> vehicles;

    // Una localització pot tenir moltes reserves
    @OneToMany(mappedBy = "localitzacio")
    private List<Reserva> reserves;

    // Una localització pot tenir moltes incidències
    @OneToMany(mappedBy = "localitzacio")
    private List<Incidencia> incidencies;


    public Localitzacio() {}

    public Localitzacio(String nom, String adreca, Double latitud, Double longitud) {
        this.nom = nom;
        this.adreca = adreca;
        this.latitud = latitud;
        this.longitud = longitud;
    }


    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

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

    public List<Reserva> getReserves() { return reserves; }

    public void setReserves(List<Reserva> reserves) { this.reserves = reserves; }

    public List<Incidencia> getIncidencies() { return incidencies; }

    public void setIncidencies(List<Incidencia> incidencies) { this.incidencies = incidencies; }
}
