package cat.copernic.demo.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "agents")
@PrimaryKeyJoinColumn(name = "id")
public class Agent extends Usuari {

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RolAgent rolAgent;

    //RELACIONS
    @OneToOne(mappedBy = "agent", optional = true)
    private Localitzacio localitzacio;

    // CONSTRUCTOR
    public Agent() {
        super();
        rolAgent = RolAgent.AGENT;
    }

    // GETTERS & SETTERS CORRECTOS
    public RolAgent getRolAgent() {
        return rolAgent;
    }

    public void setRolAgent(RolAgent rolAgent) {
        this.rolAgent = rolAgent;
    }

    public void setLocalitzacio(Localitzacio localitzacio) {
        this.localitzacio = localitzacio;
    }

    public Localitzacio getLocalitzacio() {
        return this.localitzacio;
    }

    public Agent(String dni, String nom, String email, String password, RolAgent rolAgent) {
        super();
        this.setDni(dni);
        this.setNom(nom);
        this.setEmail(email);
        this.setPassword(password);
        this.rolAgent = rolAgent;
    }

    // ROL
    public enum RolAgent {
        ADMIN,
        AGENT
    }
}