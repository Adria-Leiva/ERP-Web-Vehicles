package cat.copernic.demo.service;

import cat.copernic.demo.entities.Usuari;
import cat.copernic.demo.repository.UsuariRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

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
    public Usuari findByEmail(String email) {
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

    public List<Usuari> buscarUsuaris(String apellido, String email, String telefono) {
        
        List<Usuari> Usuaris = usuariRepository.buscarPorEmailYTelefono(email, telefono);

        
        if (apellido == null || apellido.isBlank()) {
            return Usuaris;
        }

        
        List<Usuari> filtrados = new ArrayList<>();
        for (Usuari u : Usuaris) {
            String[] partes = u.getNom().trim().split("\\s+");
            String apellidoPrincipal = partes[partes.length - 2] + " " + partes[partes.length - 1];  
            if (apellidoPrincipal.toLowerCase().contains(apellido.toLowerCase())) {
                filtrados.add(u);
            }
        }

        return filtrados;
    }
}