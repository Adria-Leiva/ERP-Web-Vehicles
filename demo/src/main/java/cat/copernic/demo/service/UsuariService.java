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

    // Constructor
    public UsuariService(UsuariRepository usuariRepository, PasswordEncoder passwordEncoder) {
        this.usuariRepository = usuariRepository;
        this.passwordEncoder = passwordEncoder;
    }

    //------------------------------- Métodes privats -------------------------------
    /**
     * Codifica la contrasenya de l'usuari amb BCrypt si no està codificada.
     * @param usuari L'usuari a processar
     */
    private void encodePassword(Usuari usuari) { 
        if (usuari.getPassword() != null && !usuari.getPassword().startsWith("$2a$")) {
            usuari.setPassword(passwordEncoder.encode(usuari.getPassword()));
        }
    }


    //----------------------------------- Métodes públics -------------------------------
    /**
     * Guardar o actualitzar un usuari a la base de dades.
     * @param usuari Usuari a guardar
     * @return Usuari guardat
     */
    public Usuari save(Usuari usuari) {
        encodePassword(usuari);                 
        return usuariRepository.save(usuari);   
    }

    /**
     * Registrar un nou usuari amb validació d'email duplicat.
     * @param usuari Usuari a registrar
     * @return Usuari registrat
     * @throws Exception Si l'email ja existeix
     */
    public Usuari registrarUsuari(Usuari usuari) throws Exception {
        if (usuariRepository.findByEmail(usuari.getEmail()) != null) {
            throw new Exception("Aquest email ja està registrat");
        }

        encodePassword(usuari);
        return usuariRepository.save(usuari);
    }

    /**
     * Buscar usuari per ID (DNI).
     * @param id ID (DNI) de l'usuari
     * @return Usuari si existeix, null en cas contrari
     */
    public Usuari findById(String id) {
        return usuariRepository.findById(id).orElse(null);
    }

    /**
     * Buscar usuari per email.
     * @param email Email de l'usuari
     * @return Usuari si existeix, null en cas contrari
     */
    public Usuari findByEmail(String email) {
        return usuariRepository.findByEmail(email);
    }

    /**
     * Llistar tots els usuaris.
     * @return Llista de tots els usuaris
     */
    public List<Usuari> findAll() {
        return usuariRepository.findAll();
    }

    /**
     * Eliminar un usuari per ID (DNI).
     * @param id ID (DNI) de l'usuari
     */
    public void delete(String id) {
        usuariRepository.deleteById(id);
    }
    //----------------------------------- COMPROVACIONS -------------------------------
    /**
     * Comprovar si un DNI ja existeix a la BD.
     * @param dni DNI a comprovar
     * @return true si existeix, false si no
     */
    public boolean existsById(String dni) {
        return usuariRepository.existsById(dni);
    }

    /**
     * Comprovar si un email ja existeix a la BD.
     * @param email Email a comprovar
     * @return true si existeix, false si no
     */
    public boolean existsByEmail(String email) {
        return usuariRepository.findByEmail(email) != null;
    }

    /**
     * Comprovar si un número de targeta de crèdit ja existeix a la BD.
     * @param numeroTargetaCredit Número de targeta a comprovar
     * @return true si existeix, false si no
     */
    public boolean existsByNumeroTargetaCredit(String numeroTargetaCredit) {
        return usuariRepository.findByNumeroTargetaCredit(numeroTargetaCredit) != null;
    }
}