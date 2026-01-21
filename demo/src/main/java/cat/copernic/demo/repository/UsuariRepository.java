package cat.copernic.demo.repository;

import cat.copernic.demo.entities.Usuari;
import cat.copernic.demo.entities.Usuari.Rol;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuariRepository extends JpaRepository<Usuari, String> {

    //------------------------------------ CONSULTES PER CAMP ÚNIC ------------------------------------
    Usuari findByEmail(String email);                                       // Buscar usuari per email
    Usuari findByNumeroTargetaCredit(String numeroTargetaCredit);           // Buscar usuari per número de targeta de crèdit
    Usuari findByDni(String dni);
    
    List<Usuari> findByRolIn(List<Rol> rols);

    boolean existsByEmail(String email);                                    // Comprovar si email existeix
    boolean existsByNumeroTargetaCredit(String numeroTargetaCredit);        // Comprovar si targeta existeix
}