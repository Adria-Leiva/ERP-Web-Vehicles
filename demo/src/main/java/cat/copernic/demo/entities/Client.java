package cat.copernic.demo.entities;

import java.util.Set;

import jakarta.persistence.*;

@Entity
@Table(name = "clients")
public class Client extends Usuari {

    

    @OneToMany(mappedBy = "client")
    private Set<Reserva> reserves;

    // Constructor vacío
    public Client() {}

    // Getters y Setters
    //public String getDni() { return dni; }
    //public void setDni(String dni) { this.dni = dni; }
    public Set<Reserva> getReserves() { return reserves; }
    public void setReserves(Set<Reserva> reserves) { this.reserves = reserves; }
}