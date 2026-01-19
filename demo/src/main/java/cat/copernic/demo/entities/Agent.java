package cat.copernic.demo.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "agents")
@PrimaryKeyJoinColumn(name = "id")
public class Agent extends Usuari {

    //RELACIONS
    @OneToOne(mappedBy = "agent", optional = true)
    private Localitzacio localitzacio;

    // CONSTRUCTOR
    public Agent() {
        super();
    }

    // GETTERS & SETTERS CORRECTOS

    public void setLocalitzacio(Localitzacio localitzacio) { this.localitzacio = localitzacio; }
    public Localitzacio getLocalitzacio() { return this.localitzacio; }

    public Agent(String dni, String nom, String email, String password) {
        super();
        this.setDni(dni);
        this.setNom(nom);
        this.setEmail(email);
        this.setPassword(password);
    }
}