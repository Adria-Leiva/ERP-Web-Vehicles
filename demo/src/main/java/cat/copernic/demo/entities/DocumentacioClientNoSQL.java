package cat.copernic.demo.entities;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.List;

/**
 * Documento MongoDB que representa la documentación asociada a una incidencia:
 * fotos, documentos PDF, informes, etc.
 * Se almacena en una colección NoSQL independiente de la base de datos relacional.
 */
@Document(collection = "documentacio_client")
public class DocumentacioClientNoSQL {

    @Id
    private String dni; // DNI del client com a clau primària

    // Llista d'URLs o noms de fitxers guardats al sistema
    private List<String> fitxers;

    // Observacions addicionals
    private String notes;

    public DocumentacioClientNoSQL() {}

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public List<String> getFitxers() {
        return fitxers;
    }

    public void setFitxers(List<String> fitxers) {
        this.fitxers = fitxers;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}