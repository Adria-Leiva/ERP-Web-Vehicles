package cat.copernic.demo.repository;

import cat.copernic.demo.entities.Usuari;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuariRepository extends JpaRepository<Usuari, Long> {

    Optional<Usuari> findByEmail(String email);
}