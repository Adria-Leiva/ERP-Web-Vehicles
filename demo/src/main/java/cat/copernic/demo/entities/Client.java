package cat.copernic.demo.entities;

import java.util.Set;

import jakarta.persistence.*;

@Entity
@Table(name = "clients")
public class Client extends Usuari {

    
    @OneToMany(mappedBy = "client")
    private Set<Reserva> reserves;

    // Constructor vacío
    public Client() {
        super();
    }
    // Constructor con parámetros
    public Client(String dni, String nom, String email, String password) {
        super();
        this.setDni(dni);
        this.setNom(nom);
        this.setEmail(email);
        this.setPassword(password);
    }

    // Getters y Setters
    public Set<Reserva> getReserves() { return reserves; }
    public void setReserves(Set<Reserva> reserves) { this.reserves = reserves; }
}