
package cat.copernic.demo.entities;


import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Id
    private String matricula;

    @Column(nullable = false)
    private Boolean disponible = true;

    @Column(nullable = false)
    private double preu;

    @Column(nullable = false)
    private int puntuacio;

    @Column(nullable = false)
    private String model;

    @Column(nullable = false)
    private int kilometratge;

    @Lob
    @Column(nullable = false)
    private String descripcio;

    @Lob
    @Basic(fetch = FetchType.LAZY)
    @Column(nullable = true)
    private byte[] fotoVehicle;

    // RELACIONS
    @JsonIgnore
    @OneToMany(mappedBy = "vehicle")
    private List<Reserva> reserves;

    @JsonIgnore
    @OneToMany(mappedBy = "vehicle")
    private List<Incidencia> incidencies;

    @ManyToOne(optional = false)
    @JoinColumn(name = "localitzacio_id", nullable = false)
    private Localitzacio localitzacio;

    // Constructors
    public Vehicle() {}

    // Getters & Setters
    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public Boolean getDisponible() {
        return disponible;
    }

    public void setDisponible(Boolean disponible) {
        this.disponible = disponible;
    }

    public double getPreu() {
        return preu;
    }

    public void setPreu(double preu) {
        this.preu = preu;
    }

    public int getPuntuacio() {
        return puntuacio;
    }

    public void setPuntuacio(double puntuacio) {
        this.puntuacio = (int) puntuacio;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getKilometratge() {
        return kilometratge;
    }

    public void setKilometratge(int kilometratge) {
        this.kilometratge = kilometratge;
    }

    public String getDescripcio() {
        return descripcio;
    }

    public void setDescripcio(String descripcio) {
        this.descripcio = descripcio;
    }

    public byte[] getFoto() {
        return fotoVehicle;
    }

    public void setFoto(byte[] fotoVehicle) {
        this.fotoVehicle = fotoVehicle;
    }

    public Localitzacio getLocalitzacio() {
        return localitzacio;
    }

    public void setLocalitzacio(Localitzacio localitzacio) {
        this.localitzacio = localitzacio;
    }


}
