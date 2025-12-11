package cat.copernic.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cat.copernic.demo.entities.Localitzacio;

@Repository
public interface LocalitzacioRepository extends JpaRepository<Localitzacio, String> {

}

