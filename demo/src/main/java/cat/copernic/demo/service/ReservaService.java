package cat.copernic.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import cat.copernic.demo.entities.Reserva;
import cat.copernic.demo.repository.ReservaRepository;

@Service
public class ReservaService {
    
    private final ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    public List<Reserva> findAll() {
        return reservaRepository.findAll();
    }
}
