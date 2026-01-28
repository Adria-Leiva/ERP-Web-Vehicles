package cat.copernic.demo.repository;

import cat.copernic.demo.entities.Usuari;
import cat.copernic.demo.entities.Usuari.Rol;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

@Repository
public interface UsuariRepository extends JpaRepository<Usuari, String> {

    //----------------------------------- CERCA PER CAMP ÚNIC -------------------------------
    // Buscar usuari per email
    Optional<Usuari> findByEmail(String email);

    // Buscar usuari per número de targeta de crèdit
    Optional<Usuari> findByNumeroTargetaCredit(String numeroTargetaCredit);

    // Buscar usuari per telèfon
    Optional<Usuari> findByTelefon(String telefon);

    // Buscar usuari per DNI (PK)
    Optional<Usuari> findByDni(String dni);


    //----------------------------------- EXISTEIXEN PER CAMP -------------------------------
    boolean existsByEmail(String email);                                // Comprovar si l'email existeix
    boolean existsByNumeroTargetaCredit(String numeroTargetaCredit);    // Comprovar si la targeta existeix
    boolean existsByTelefon(String telefon);                            // Comprovar si el telèfon existeix
    boolean existsByDni(String dni);                                    // Comprovar si el DNI existeix


    //----------------------------------- CONSULTES PER ROLS -------------------------------
    // Retornar tots els usuaris amb rol dins de la llista indicada
    List<Usuari> findByRolIn(List<Rol> rols); 


    //----------------------------------- QUERIES PERSONALITZADES -------------------------------
    // Buscar per email i telèfon amb opcions nules
    @Query("""
        SELECT u FROM Usuari u
        WHERE (:email IS NULL OR LOWER(u.email) LIKE LOWER(CONCAT('%', :email, '%')))
          AND (:telefon IS NULL OR u.telefon LIKE CONCAT('%', :telefon, '%'))
    """)
    List<Usuari> buscarPorEmailYTelefono(
        @Param("email") String email,
        @Param("telefon") String telefon
    );

    // Query dinàmica per filtrar clients segons nom, email i telèfon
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

    
    

    @Query("SELECT u FROM Usuari u WHERE u.rol = 'CLIENT' OR u.rol = 'NO_REGISTRAT'")
    List<Usuari> findAllClients();
    
}