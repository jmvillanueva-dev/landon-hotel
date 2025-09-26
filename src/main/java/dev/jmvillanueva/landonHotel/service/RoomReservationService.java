package dev.jmvillanueva.landonHotel.service;

import dev.jmvillanueva.landonHotel.data.entity.Guest;
import dev.jmvillanueva.landonHotel.data.entity.Reservation;
import dev.jmvillanueva.landonHotel.data.entity.Room;
import dev.jmvillanueva.landonHotel.data.repository.GuestRepository;
import dev.jmvillanueva.landonHotel.data.repository.ReservationRepository;
import dev.jmvillanueva.landonHotel.data.repository.RoomRepository;
import dev.jmvillanueva.landonHotel.service.model.RoomReservation;
import io.micrometer.common.util.StringUtils;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class RoomReservationService {

  private final GuestRepository guestRepository;
  private final RoomRepository roomRepository;
  private final ReservationRepository reservationRepository;

  public RoomReservationService(GuestRepository guestRepository, RoomRepository roomRepository, ReservationRepository reservationRepository) {
    this.guestRepository = guestRepository;
    this.roomRepository = roomRepository;
    this.reservationRepository = reservationRepository;
  }

  public List<RoomReservation> getRoomReservationsForDate(String reservationDate) {
    Date date = null;
    if(StringUtils.isNotEmpty(reservationDate)){
      date = Date.valueOf(reservationDate);
    } else {
      date = new Date(new java.util.Date().getTime());
    }

    Map<Long, RoomReservation> roomReservations = new HashMap<>();
    List<Room> rooms = this.roomRepository.findAll();
    rooms.forEach(room -> {
      RoomReservation roomReservation = new RoomReservation();
      roomReservation.setRoomId(room.getId());
      roomReservation.setRoomName(room.getName());
      roomReservation.setRoomNumber(room.getRoomNumber());
      roomReservations.put(roomReservation.getRoomId(), roomReservation);
    });
    List<Reservation> reservations = this.reservationRepository.findAllByResDate(date);
    reservations.forEach(reservation -> {
      RoomReservation roomReservation = roomReservations.get(reservation.getRoomId());
      roomReservation.setReservationId(reservation.getReservationId());
      roomReservation.setReservationDate(reservation.getResDate().toString());
      Optional<Guest> guest = this.guestRepository.findById(reservation.getGuestId());
      roomReservation.setGuestId(guest.get().getGuestId());
      roomReservation.setFirstName(guest.get().getFirstName());
      roomReservation.setLastName(guest.get().getLastName());
    });
    return roomReservations.values().stream().toList();
  }
}
