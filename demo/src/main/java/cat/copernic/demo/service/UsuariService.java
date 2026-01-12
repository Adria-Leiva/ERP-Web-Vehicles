package cat.copernic.demo.service;

import cat.copernic.demo.entities.Usuari;
import cat.copernic.demo.repository.UsuariRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuariService {

    private final UsuariRepository usuariRepository;

    public UsuariService(UsuariRepository usuariRepository) {
        this.usuariRepository = usuariRepository;
    }

    // Crear o guardar usuari
    public Usuari save(Usuari usuari) {
        if (!usuari.getPassword().startsWith("$2a$")) { // Hash només si no està fet
            usuari.setPassword(passwordEncoder.encode(usuari.getPassword()));
        }

        return usuariRepository.save(usuari);
    }

    // Buscar usuari per ID
    public Usuari findById(String id) {
        return usuariRepository.findById(id).orElse(null);
    }

    // Buscar usuari per email (per login)
    public Usuari findByEmail(String email) {
        return usuariRepository.findByEmail(email);
    }

    // Llistar tots els usuaris
    public List<Usuari> findAll() {
        return usuariRepository.findAll();
    }

    //  Eliminar usuari
    public void delete(String id) {
        usuariRepository.deleteById(id);
    }
}