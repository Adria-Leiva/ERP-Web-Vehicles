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
    public Client(String dni, String nom, String cognoms, String email, String password) {
        super();
        this.setDNI(dni);
        this.setNom(nom);
        this.setCognoms(cognoms);
        this.setEmail(email);
        this.setPassword(password);
    }

    // Getters y Setters
    //public String getDni() { return dni; }
    //public void setDni(String dni) { this.dni = dni; }
    public Set<Reserva> getReserves() { return reserves; }
    public void setReserves(Set<Reserva> reserves) { this.reserves = reserves; }
}