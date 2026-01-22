package cat.copernic.demo.repository;

import cat.copernic.demo.entities.Usuari;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UsuariRepository extends JpaRepository<Usuari, String> {

    //Usuari findByEmail(String email);
    Optional<Usuari> findByDni(String dni);
    Optional<Usuari> findByTelefon(String telefon);

   
    Optional<Usuari> findByEmail(String email);

    // Query dinámica para filtrar por nombre, email y teléfono
    @Query("""
        SELECT u FROM Usuari u
        WHERE (:nom IS NULL OR LOWER(u.nom) LIKE LOWER(CONCAT('%', :nom, '%')))
          AND (:email IS NULL OR LOWER(u.email) LIKE LOWER(CONCAT('%', :email, '%')))
          AND (:telefon IS NULL OR u.telefon = :telefon)
          AND (u.rol = 'NO_REGISTRAT' OR u.rol = 'CLIENT')
    """)
    List<Usuari> buscarClientsFiltres(
            @Param("nom") String nom,
            @Param("email") String email,
            @Param("telefon") String telefon
    );

    boolean existsByEmail(String email);
    boolean existsByTelefon(String telefon);
    boolean existsByDni(String dni);
}