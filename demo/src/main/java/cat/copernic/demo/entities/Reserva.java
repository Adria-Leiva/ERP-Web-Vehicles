package cat.copernic.demo.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "reserves")
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate dataInici;

    @Column(nullable = false)
    private LocalDate dataFi;

    @Column(nullable = false)
    private double importPagat;

    @Column(nullable = false)
    private double fiança;

    @Column
    private boolean anulada = false;  // canviat

    @Column
    private String codiReserva;

    /* ==== RELACIONS ====*/

    @ManyToOne(optional = true)
    @JoinColumn(name = "matricula",nullable = false)
    private Vehicle vehicleReservat;

    @ManyToOne(optional = true)
    @JoinColumn(name = "DNI", nullable = false)
    private Client ClientReservant;



    /* ==== CONSTRUCTORS, GETTERS, SETTERS ==== */
    public Reserva() {}
    public Reserva(Client ClientReservant, Vehicle vehicleReservat, LocalDate dataInici, LocalDate dataFi, double importPagat, double fiança, boolean anulada, String codiReserva) {
        this.ClientReservant = ClientReservant;
        this.vehicleReservat = vehicleReservat;
        this.dataInici = dataInici;
        this.dataFi = dataFi;
        this.importPagat = importPagat;
        this.fiança = fiança;
        this.anulada = anulada;
        this.codiReserva = codiReserva;
    }

    // Getters i Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Client getClientReservant() { return ClientReservant; }
    public void setClientReservant(Client ClientReservant) { this.ClientReservant = ClientReservant; }

    public Vehicle getVehicleReservat() { return vehicleReservat; }
    public void setVehicleReservat(Vehicle vehicleReservat) { this.vehicleReservat = vehicleReservat; }

    public LocalDate getDataInici() { return dataInici; }
    public void setDataInici(LocalDate dataInici) { this.dataInici = dataInici; }

    public LocalDate getDataFi() { return dataFi; }
    public void setDataFi(LocalDate dataFi) { this.dataFi = dataFi; }

    public double getImportPagat() { return importPagat; }
    public void setImportPagat(double importPagat) { this.importPagat = importPagat; }

    public double getFiança() { return fiança; }
    public void setFiança(double fiança) { this.fiança = fiança; }

    public boolean isAnulada() { return anulada; }
    public void setAnulada(boolean anulada) { this.anulada = anulada; }

    public String getCodiReserva() { return codiReserva; }
    public void setCodiReserva(String codiReserva) { this.codiReserva = codiReserva; }
}