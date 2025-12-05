package cat.copernic.demo.repository;

import cat.copernic.demo.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, String> {

    Client findByDni(String dni);
    Client findByEmail(String email);
}