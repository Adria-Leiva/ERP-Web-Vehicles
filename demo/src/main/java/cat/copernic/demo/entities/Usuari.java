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
    @NotBlank(message = "El DNI és obligatori")
    private String dni;

    @Column(nullable = false)
    @NotBlank(message = "El nom és obligatori")
    private String nom;

    @Lob
    @Column(nullable = true) // foto pot ser null
    private byte[] foto;

    @Column(nullable = false, unique = true)
    @NotBlank(message = "L'email és obligatori")
    @Email(message = "El format de l'email és incorrecte")
    private String email;

    @Column(nullable = false)
    @NotBlank(message = "La contrasenya és obligatòria")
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