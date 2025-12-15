package cat.copernic.demo.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "usuaris")
@Inheritance(strategy = InheritanceType.JOINED)
public class Usuari {

    @Id
    @Column(nullable = false,unique = true)
    private String dni;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String Cognoms;

    @Lob
    @Column(nullable = false)
    private byte[] foto;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column
    private String rol; // CLIENT, AGENT, ADMIN

    

    // Constructor vacío
    public Usuari() {}

    // Getters y Setters
    public String getDNI() { return dni; }
    public void setDNI(String dni) { this.dni = dni; }

    public String getNom() { return Cognoms; }
    public void setNom(String Cognoms) { this.Cognoms = Cognoms; }

    public String getCognoms() { return Cognoms; }
    public void setCognoms(String Cognoms) { this.Cognoms = Cognoms; }

    public byte[] getFoto() { return foto; }
    public void setFoto(byte[] foto) { this.foto = foto; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
}