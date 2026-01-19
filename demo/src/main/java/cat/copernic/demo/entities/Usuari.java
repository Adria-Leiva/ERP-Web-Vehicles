package cat.copernic.demo.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "usuaris")
@Inheritance(strategy = InheritanceType.JOINED)
public class Usuari {

    @Id
    @Column(nullable = false,unique = true)
    private String dni;

    @Column(nullable = false)
    private String nom;

    @Lob
    @Column(nullable = false)
    private byte[] foto;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Pattern( //es per aplicar una regex que validi el format del telefon
        regexp = "^[0-9]{9}$",
        message = "El teléfono debe tener 9 dígitos"
    )
    @Column(nullable = false)
    private String telefon;

    @Column
    private String rol; // CLIENT, AGENT, ADMIN

    // Constructor vacío
    public Usuari() {}

    // Getters y Setters
    public String getDni() { return dni;}
    public void setDni(String dni) { this.dni = dni; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public byte[] getFoto() { return foto; }
    public void setFoto(byte[] foto) { this.foto = foto; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
    public String getTelefon() { return telefon; }
    public void setTelefon(String telefon) { this.telefon = telefon; }
}