package cat.copernic.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import cat.copernic.demo.entities.Reserva;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {


}