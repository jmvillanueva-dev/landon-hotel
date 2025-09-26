package dev.jmvillanueva.landonHotel.data.repository;

import dev.jmvillanueva.landonHotel.data.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.sql.Date;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

  List<Reservation> findAllByResDate(Date resDate);
}
