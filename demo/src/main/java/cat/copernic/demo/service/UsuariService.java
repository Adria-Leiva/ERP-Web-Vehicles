package cat.copernic.demo.service;

import cat.copernic.demo.entities.Usuari;
import cat.copernic.demo.repository.UsuariRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuariService {

    private final UsuariRepository usuariRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuariService(UsuariRepository usuariRepository, PasswordEncoder passwordEncoder) {
        this.usuariRepository = usuariRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Mètode per codifica la contrasenya amb BCrypt si no ho està encara
    private void encodePassword(Usuari usuari) { 
        if (usuari.getPassword() != null && !usuari.getPassword().startsWith("$2a$")) {
            usuari.setPassword(passwordEncoder.encode(usuari.getPassword()));
        }
    }

    // Crear o guardar usuari
    public Usuari save(Usuari usuari) {
        encodePassword(usuari);                 // Codificar la contrasenya abans de guardar
        return usuariRepository.save(usuari);   // Guardar usuari a la base de dades
    }
    
    // Registrar un nou usuari amb validació d'email duplicat
    public Usuari registrarUsuari(Usuari usuari) throws Exception {
        // Comprovar si l'email ja està registrat
        if (usuariRepository.findByEmail(usuari.getEmail()) != null) {
            throw new Exception("Aquest email ja està registrat");
        }

        encodePassword(usuari);                     // Codificar la contrasenya abans de guardar
        return usuariRepository.save(usuari);       // Guardar usuari a la base de dades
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

    // Eliminar usuari
    public void delete(String id) {
        usuariRepository.deleteById(id);
    }
}