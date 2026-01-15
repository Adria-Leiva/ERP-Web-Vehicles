package cat.copernic.demo.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "usuaris")
@Inheritance(strategy = InheritanceType.JOINED)
public class Usuari {

    @Id
    @Column(nullable = false, unique = true)
    private String dni;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String dataCaducitatDni;

    @Lob
    @Column(nullable = true) // foto pot ser null
    private byte[] foto;

    @Column(nullable = false)
    private String tipusLlicencia;

    @Column(nullable = false)
    private String dataCaducitatLlicencia;
    
    @Lob
    @Column(nullable = true) // fotoLlicencia pot ser null
    private byte[] fotoLlicencia;

    @Column(nullable = false, unique = true)
    private String numeroTargetaCredit;

    @Column(nullable = false)
    private String adrecaDomicili;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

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
}