package cat.copernic.demo.entities;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "historic_reserves")
public class HistoricReservesNoSQL {

    @Id
    private String id;
    private String vehicleMatricula;
    private String clientDni;
    private String dataInici;
    private String dataFi;

    // Constructors, getters i setters

    public HistoricReservesNoSQL() {
    }

    public HistoricReservesNoSQL(String vehicleMatricula, String clientDni, String dataInici, String dataFi) {
        this.vehicleMatricula = vehicleMatricula;
        this.clientDni = clientDni;
        this.dataInici = dataInici;
        this.dataFi = dataFi;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getVehicleMatricula() {
        return vehicleMatricula;
    }

    public void setVehicleMatricula(String vehicleMatricula) {
        this.vehicleMatricula = vehicleMatricula;
    }

    public String getClientDni() {
        return clientDni;
    }

    public void setClientDni(String clientDni) {
        this.clientDni = clientDni;
    }

    public String getDataInici() {
        return dataInici;
    }

    public void setDataInici(String dataInici) {
        this.dataInici = dataInici;
    }

    public String getDataFi() {
        return dataFi;
    }

    public void setDataFi(String dataFi) {
        this.dataFi = dataFi;
    }
}
