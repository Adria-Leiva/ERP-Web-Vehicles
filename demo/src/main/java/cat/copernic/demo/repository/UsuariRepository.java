package cat.copernic.demo.repository;

import cat.copernic.demo.entities.Usuari;
import cat.copernic.demo.entities.Usuari.Rol;

import java.util.List;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

@Repository
public interface UsuariRepository extends JpaRepository<Usuari, String> {

    //------------------------------------ CONSULTES PER CAMP ÚNIC ------------------------------------
    Usuari findByEmail(String email);                                       // Buscar usuari per email
    Usuari findByNumeroTargetaCredit(String numeroTargetaCredit);           // Buscar usuari per número de targeta de crèdit
    Usuari findByDni(String dni);
    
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
    

}