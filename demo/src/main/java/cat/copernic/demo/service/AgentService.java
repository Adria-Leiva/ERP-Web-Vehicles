package cat.copernic.demo.service;

import cat.copernic.demo.entities.Reserva;
import cat.copernic.demo.entities.Vehicle;
import cat.copernic.demo.repository.ReservaRepository;
import cat.copernic.demo.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgentService {

    private final VehicleRepository vehicleRepository;
    private final ReservaRepository reservaRepository;

    public AgentService(VehicleRepository vehicleRepository,
                        ReservaRepository reservaRepository) {
        this.vehicleRepository = vehicleRepository;
        this.reservaRepository = reservaRepository;
    }

    // Crear vehicle
    public Vehicle crearVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    // Editar vehicle
    public Vehicle editarVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    // Eliminar vehicle
    public void eliminarVehicle(String matricula) {
        vehicleRepository.deleteById(matricula);
    }

    // Consultar reserves
    public List<Reserva> llistarReserves() {
        return reservaRepository.findAll();
    }

    // Aprovar reserva
    public Reserva aprovarReserva(Long reservaId) {
        Reserva reserva = reservaRepository.findById(reservaId).orElse(null);
        if (reserva != null) {
            reserva.setAnulada(false);
            return reservaRepository.save(reserva);
        }
        return null;
    }

    // Rebutjar reserva
    public Reserva rebutjarReserva(Long reservaId) {
        Reserva reserva = reservaRepository.findById(reservaId).orElse(null);
        if (reserva != null) {
            reserva.setAnulada(true);
            return reservaRepository.save(reserva);
        }
        return null;
    }
}
