package cat.copernic.demo.service;

import cat.copernic.demo.entities.Usuari;
import cat.copernic.demo.repository.UsuariRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuariService {

    private final UsuariRepository usuariRepository;

    public UsuariService(UsuariRepository usuariRepository) {
        this.usuariRepository = usuariRepository;
    }

    /** Crear o guardar usuari */
    public Usuari save(Usuari usuari) {
        return usuariRepository.save(usuari);
    }

    /** Buscar usuari per ID */
    public Usuari findById(String id) {
        return usuariRepository.findById(id).orElse(null);
    }

    /** Buscar usuari per email (per login) */
    public Optional<Usuari> findByEmail(String email) {
        return usuariRepository.findByEmail(email);
    }

    /** Llistar tots els usuaris */
    public List<Usuari> findAll() {
        return usuariRepository.findAll();
    }

    /** Eliminar usuari */
    public void delete(String id) {
        usuariRepository.deleteById(id);
    }

    public List<Usuari> buscarUsuarisFiltres(String nom, String email, String telefon) {

        // Validación de formato
        if (nom != null && !nom.isBlank() && !nom.matches("^[A-Za-zÀ-ÿ\\s'-]{2,50}$")) {
            throw new IllegalArgumentException("Format de nom incorrecte");
        }

        if (email != null && !email.isBlank() && !email.matches("^[a-zA-Z0-9._%+-]*@[a-zA-Z0-9.-]*\\.[a-zA-Z]{2,}$")) {
            throw new IllegalArgumentException("Format email incorrecte");
        }

        if (telefon != null && !telefon.isBlank() && !telefon.matches("^[0-9]{9}$")) {
            throw new IllegalArgumentException("Formato de telèfon incorrecte");
        }

        // Convertir strings vacíos en null para la query
        if (nom != null && nom.isBlank()) nom = null;
        if (email != null && email.isBlank()) email = null;
        if (telefon != null && telefon.isBlank()) telefon = null;

        return usuariRepository.buscarClientsFiltres(nom, email, telefon);
    }
}