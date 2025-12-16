package cat.copernic.demo.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "agents")
@PrimaryKeyJoinColumn(name = "id")
public class Agent extends Usuari {

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RolAgent rolAgent;

    // Rol
    public enum RolAgent {
        AGENT,
        ADMIN
    }
    // Constructor vacío
    public Agent() {
        super();
        rolAgent = RolAgent.AGENT;
    }

    public Agent (String dni, String nom, String cognoms, String email, String password, RolAgent rolAgent) {
        super();
        this.setDNI(dni);
        this.setNom(nom);
        this.setCognoms(cognoms);
        this.setEmail(email);
        this.setPassword(password);
        this.rolAgent = rolAgent;
    }

    // Getters y Setters
    //public String getDni() { return dni; }
    //public void setDni(String dni) { this.dni = dni; }

    public RolAgent getRolAgent() { return rolAgent; }
    public void setRolAgent(RolAgent rolAgent) { this.rolAgent = rolAgent; }
    public void setLocalitzacio(Localitzacio localitzacio) { this.localitzacio = localitzacio; }
    public Localitzacio getLocalitzacio() { return this.localitzacio; }

    //RELACIONS
    @OneToOne(mappedBy = "agent", optional = true)
    private Localitzacio localitzacio;
}