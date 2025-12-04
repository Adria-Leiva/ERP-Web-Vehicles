package cat.copernic.demo.entities;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Documento MongoDB que representa el histórico de cambios de una incidencia.
 * No forma parte de la base de datos relacional (MySQL/PostgreSQL).
 * Se almacena en una colección NoSQL para mantener registros históricos.
 */
@Document(collection = "historic_incidencies")
public class HistoricIncidenciesNoSQL {

    // ID único del documento en MongoDB 
    @Id
    private String mongoId;

    // ID de la incidencia en la base de datos relacional
    private Long idIncidencia;

    // Estado antes del cambio (por ejemplo: "OBERTA")
    private String estatAnterior;

    // Estado después del cambio ("TANCADA")
    private String estatNou;

    // Fecha y hora del cambio (guardada como string para más flexibilidad en Mongo)
    private String dataHora;

    // Descripción de la incidencia en ese momento
    private String descripcio;

    // Matrícula del vehículo asociado
    private String matriculaVehicle;

    /**
     * Constructor vacío requerido por los mapeadores de Spring Data MongoDB.
     */
    public HistoricIncidenciesNoSQL() {}

    // GETTERS y SETTERS

    public String getMongoId() {
        return mongoId;
    }
    public void setMongoId(String mongoId) {
        this.mongoId = mongoId;
    }

    public Long getIdIncidencia() {
        return idIncidencia;
    }
    public void setIdIncidencia(Long idIncidencia) {
        this.idIncidencia = idIncidencia;
    }

    public String getEstatAnterior() {
        return estatAnterior;
    }
    public void setEstatAnterior(String estatAnterior) {
        this.estatAnterior = estatAnterior;
    }

    public String getEstatNou() {
        return estatNou;
    }
    public void setEstatNou(String estatNou) {
        this.estatNou = estatNou;
    }

    public String getDataHora() {
        return dataHora;
    }
    public void setDataHora(String dataHora) {
        this.dataHora = dataHora;
    }

    public String getDescripcio() {
        return descripcio;
    }
    public void setDescripcio(String descripcio) {
        this.descripcio = descripcio;
    }

    public String getMatriculaVehicle() {
        return matriculaVehicle;
    }
    public void setMatriculaVehicle(String matriculaVehicle) {
        this.matriculaVehicle = matriculaVehicle;
    }
}
