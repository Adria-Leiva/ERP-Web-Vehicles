package cat.copernic.demo.entities;

import jakarta.persistence.*;
import java.util.Set;

@Entity
@Table(name = "usuaris")
@Inheritance(strategy = InheritanceType.JOINED)
public class Usuari {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String Cognoms;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column
    private String rol; // CLIENT, AGENT, ADMIN

    @OneToMany(mappedBy = "usuari", cascade = CascadeType.ALL)
    private Set<Reserva> reserves;

    // Constructor vacío
    public Usuari() {}

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return Cognoms; }
    public void setNom(String Cognoms) { this.Cognoms = Cognoms; }

    public String getCognoms() { return Cognoms; }
    public void setCognoms(String Cognoms) { this.Cognoms = Cognoms; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    public Set<Reserva> getReserves() { return reserves; }
    public void setReserves(Set<Reserva> reserves) { this.reserves = reserves; }
}