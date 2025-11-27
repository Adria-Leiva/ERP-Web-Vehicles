package cat.copernic.demo.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Incidencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descripcio;

    private LocalDateTime inici;
    private LocalDateTime fi;

    private boolean tancada;

    @ManyToOne
    private Vehicle vehicle;

    @ManyToOne
    private Agent agent;

    public Incidencia() {}
}

