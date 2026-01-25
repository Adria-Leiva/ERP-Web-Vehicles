package cat.copernic.demo.repository;

import cat.copernic.demo.entities.Usuari;
import cat.copernic.demo.entities.Usuari.Rol;

import java.util.List;


import java.util.List;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

@Repository
public interface UsuariRepository extends JpaRepository<Usuari, String> {

    //------------------------------------ CONSULTES PER CAMP ÚNIC ------------------------------------
    //Usuari findByEmail(String email);                                       // Buscar usuari per email
    Usuari findByNumeroTargetaCredit(String numeroTargetaCredit);           // Buscar usuari per número de targeta de crèdit
    
    
    List<Usuari> findByRolIn(List<Rol> rols);

    boolean existsByEmail(String email);                                    // Comprovar si email existeix
    boolean existsByNumeroTargetaCredit(String numeroTargetaCredit);        // Comprovar si targeta existeix
    @Query("""
    SELECT u FROM Usuari u
    WHERE (:email IS NULL OR LOWER(u.email) LIKE LOWER(CONCAT('%', :email, '%')))
      AND (:telefon IS NULL OR u.telefon LIKE CONCAT('%', :telefon, '%'))
    """)
    List<Usuari> buscarPorEmailYTelefono(
        @Param("email") String email,
        @Param("telefon") String telefon
);

  
    boolean existsByDni(String dni);
    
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

    
    boolean existsByTelefon(String telefon);

    @Query("SELECT u FROM Usuari u WHERE u.rol = 'CLIENT' OR u.rol = 'NO_REGISTRAT'")
    List<Usuari> findAllClients();
    
}