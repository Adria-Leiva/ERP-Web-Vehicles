package cat.copernic.demo.entities;


import java.util.List;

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

    @Column (nullable = false)
    private Boolean disponible;

    @Column (nullable = false)
    private String localitzacio;

    @Column (nullable = false)
    private int puntuacio;

    @Column (nullable = false)
    private String model;

    @Column (nullable = false)
    private int kilometratge;

    @Lob
    @Column (nullable = false)
    private String descripcio;

    @Lob
    /*
     *  @Basic(fetch = FetchType.LAZY)
     *  LAZY (carga diferida): Trae el valor de fotoVehicle solo cuando lo necesitas,
     *  es decir, cuando llamas a vehicule.getFoto().
     *  Esto es útil si la foto es grande y no siempre la necesitas,
     *  ya que evita cargar datos innecesarios desde la base de datos.
    */
    @Basic(fetch = FetchType.LAZY)
    @Column (nullable = false)
    private byte[] foto_Vehicle;

    /*
        RELACIONS
    */
    @OneToMany(mappedBy = "vehicle")
    private List<Reserva> reserves;

    @OneToMany(mappedBy = "vehicle")
    private List<Incidencia> incidencies;

    @ManyToOne(optional = false)
    @JoinColumn(name = "localitzacio_id")
    private Localitzacio localitzacioVehicle;


    // Constructors
    public Vehicle() {}

    public Vehicle(String matricula, Boolean disponible, String localitzacio, int puntuacio, String model,
            int kilometratge, String descripcio, byte[] foto)
    {
        this.matricula = matricula;
        this.disponible = disponible;
        this.localitzacio = localitzacio;
        this.puntuacio = puntuacio;
        this.model = model;
        this.kilometratge = kilometratge;
        this.descripcio = descripcio;
        this.foto_Vehicle = foto;
    }
    //Getters i Setters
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
    public String getLocalitzacio() {
        return localitzacio;
    }
    public void setLocalitzacio(String localitzacio) {
        this.localitzacio = localitzacio;
    }
    public int getPuntuacio() {
        return puntuacio;
    }
    public void setPuntuacio(int puntuacio) {
        this.puntuacio = puntuacio;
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

    //getters setters descripcio i fotos
    public String getDescripcio() {
        return descripcio;
    }
    public void setDescripcio(String descripcio) {
        this.descripcio = descripcio;
    }
    public byte[] getFoto() {
        return foto_Vehicle;
    }
    public void setFoto(byte[] foto) {
        this.foto_Vehicle = foto;
    }

}
