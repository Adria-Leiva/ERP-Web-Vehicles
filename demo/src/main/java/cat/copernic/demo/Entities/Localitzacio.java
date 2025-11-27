package cat.copernic.demo.Entities;

import jakarta.persistence.*;

@Entity
public class Localitzacio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String adreca;

    private Double latitud;
    private Double longitud;

    public Localitzacio() {}
}
