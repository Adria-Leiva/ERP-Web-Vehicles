package cat.copernic.demo.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "clients")
public class Client extends Usuari {

    @Id
    @Column(nullable = false, unique = true)
    private String dni;

    // Constructor vacío
    public Client() {}

    // Getters y Setters
    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }
}