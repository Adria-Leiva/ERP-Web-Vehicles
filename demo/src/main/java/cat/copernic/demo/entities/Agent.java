package cat.copernic.demo.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "agent")
public class Agent {

    @Id
    @GeneratedValue(generator = "uuid")
    @Column(length = 255)
    private String id;

    @Column(nullable = false, unique = true)
    private String DNI;

    private String nom;
    private String email;
    private String password;

    @Column(name = "rol_agent")
    private RolAgent rolAgent;


    // CONSTRUCTOR
    public Agent() {
        // Constructor vacío obligatorio para JPA
    }


    // GETTERS & SETTERS
    public String getId() { return id; }

    public String getDNI() { return DNI; } 
    public void setDNI(String DNI) { this.DNI = DNI; } 

    public String getNom() { return nom; } 
    public void setNom(String nom) { this.nom = nom; }

    public String getEmail() { return email; } 
    public void setEmail(String email) { this.email = email; } 

    public String getPassword() { return password; } 
    public void setPassword(String password) { this.password = password; } 

    public RolAgent getRolAgent() { return rolAgent; } 
    public void setRolAgent(RolAgent rolAgent) { this.rolAgent = rolAgent; }
    public void setLocalitzacio(Localitzacio localitzacio) { this.localitzacio = localitzacio; }
    public Localitzacio getLocalitzacio() { return this.localitzacio; }


    // ROL
    public enum RolAgent {
        ADMIN,
        AGENT
    }
}