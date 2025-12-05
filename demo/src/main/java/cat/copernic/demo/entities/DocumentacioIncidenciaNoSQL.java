package cat.copernic.demo.entities;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.List;

/**
 * Documento MongoDB que representa la documentación asociada a una incidencia:
 * fotos, documentos PDF, informes, etc.
 * Se almacena en una colección NoSQL independiente de la base de datos relacional.
 */
@Document(collection = "documentacio_incidencia")
public class DocumentacioIncidenciaNoSQL {

    // ID único del documento en MongoDB
    @Id
    private String mongoId;

    // ID de la incidencia a la que pertenece este documento (clave lógica)
    private Long idIncidencia;

    // Rutas de fotos asociadas a la incidencia
    private List<String> fotos;

    // Rutas de documentos (PDF, TXT...) asociados a la incidencia
    private List<String> documents;

    /**
     * Constructor vacío requerido por Spring Data MongoDB.
     */
    public DocumentacioIncidenciaNoSQL() {}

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

    public List<String> getFotos() {
        return fotos;
    }
    public void setFotos(List<String> fotos) {
        this.fotos = fotos;
    }

    public List<String> getDocuments() {
        return documents;
    }
    public void setDocuments(List<String> documents) {
        this.documents = documents;
    }
}

