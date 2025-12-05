package cat.copernic.demo.repository;

import cat.copernic.demo.entities.Usuari;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuariRepository extends JpaRepository<Usuari, Long> {

    Usuari findByEmail(String email);

}