package cat.copernic.demo.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "agents")
@PrimaryKeyJoinColumn(name = "id")
public class Agent extends Usuari {

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RolAgent rolAgent;

    @OneToOne(mappedBy = "agent")
    private Localitzacio localitzacio;

    // Constructor vacío
    public Agent() {}

    // Getters y Setters
    //public String getDni() { return dni; }
    //public void setDni(String dni) { this.dni = dni; }

    public RolAgent getRolAgent() { return rolAgent; }
    public void setRolAgent(RolAgent rolAgent) { this.rolAgent = rolAgent; }

    // Rol
    public enum RolAgent {
        AGENT,
        ADMIN
    }
}