package cat.copernic.demo.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import cat.copernic.demo.entities.Usuari;
import cat.copernic.demo.entities.Usuari.Rol;
import cat.copernic.demo.repository.UsuariRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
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

        // ----------------- VALIDACIÓ DE DUPLICATS -----------------
        if (usuariRepository.findByEmail(usuari.getEmail()) != null) { // Comprovar si ja existeix un usuari amb el mateix email
            throw new Exception("Aquest email ja està registrat"); // Llençar excepció si l'email ja està registrat
        }   
        if (usuariRepository.existsById(usuari.getDni())) { // Comprovar si ja existeix un usuari amb el mateix DNI
            throw new Exception("Aquest DNI ja està registrat"); // Llençar excepció si el DNI ja està registrat
        }


        // ----------------- CODIFICACIÓ DE LA CONTRASENYA -----------------
        encodePassword(usuari); // Assegurar que la contrasenya es guarda xifrada amb BCrypt


        // ----------------- ASSIGNACIÓ DEL ROL PER DEFECTE -----------------
        if (usuari.getRol() == null) {
            usuari.setRol(Rol.NO_REGISTRAT);
        }


        // ----------------- GUARDA A LA BASE DE DADES -----------------
        return usuariRepository.save(usuari); // Retornar l'usuari un cop guardat
    }

    /**
     * Buscar usuari per ID (DNI).
     * @param dni ID (DNI) de l'usuari
     * @return Usuari si existeix, null en cas contrari
     */
    public Usuari findById(String dni) {
        return usuariRepository.findById(dni).orElse(null);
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
     * @param dni ID (DNI) de l'usuari
     */
    public void delete(String dni) {
        usuariRepository.deleteById(dni);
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

    //----------------------------------- CLIENTES -------------------------------
    public List<Usuari> findAllClients() {
        return usuariRepository.findByRolIn(Arrays.asList(Rol.NO_REGISTRAT, Rol.CLIENT));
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