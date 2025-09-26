package dev.jmvillanueva.landonHotel.web.api;

import dev.jmvillanueva.landonHotel.data.entity.Reservation;
import dev.jmvillanueva.landonHotel.data.repository.ReservationRepository;
import dev.jmvillanueva.landonHotel.web.exception.BadRequestException;
import dev.jmvillanueva.landonHotel.web.exception.NotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/reservations")
public class ReservationsApiController {

  private final ReservationRepository reservationRepository;

  public ReservationsApiController(ReservationRepository reservationRepository) {
    this.reservationRepository = reservationRepository;
  }

  @GetMapping
  public List<Reservation> getAllReservations() {
     return this.reservationRepository.findAll();
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public Reservation createReservation(@RequestBody Reservation reservation) {
    return this.reservationRepository.save(reservation);
  }

  @GetMapping("/{id}")
  public Reservation getReservationById(@PathVariable("id") long id) {
    Optional<Reservation> reservation = this.reservationRepository.findById(id);
    if (reservation.isEmpty()) {
      throw new NotFoundException("Reservation with id " + id + " not found");
    }
    return reservation.get();
  }

  @PutMapping("/{id}")
  public Reservation updateReservation(@PathVariable("id") long id, @RequestBody Reservation reservation) {
    if (id != reservation.getReservationId()) {
      throw new BadRequestException("Reservation with id " + id + " not found");
    }
    return this.reservationRepository.save(reservation);
  }

  @DeleteMapping("/{id}")
  public void deleteReservationById(@PathVariable("id") long id) {
    this.reservationRepository.deleteById(id);
  }
}
