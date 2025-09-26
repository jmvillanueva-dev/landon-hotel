package dev.jmvillanueva.landonHotel;

import dev.jmvillanueva.landonHotel.data.entity.Guest;
import dev.jmvillanueva.landonHotel.data.entity.Reservation;
import dev.jmvillanueva.landonHotel.data.repository.GuestRepository;
import dev.jmvillanueva.landonHotel.data.repository.ReservationRepository;
import dev.jmvillanueva.landonHotel.data.repository.RoomRepository;
import dev.jmvillanueva.landonHotel.data.entity.Room;
import dev.jmvillanueva.landonHotel.service.RoomReservationService;
import dev.jmvillanueva.landonHotel.service.model.RoomReservation;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;


import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Component
public class CLRunner implements CommandLineRunner {

  private final RoomRepository roomRepository;
  private final ReservationRepository reservationRepository;
  private final GuestRepository guestRepository;
  private final RoomReservationService roomReservationService;

  public CLRunner(RoomRepository roomRepository, ReservationRepository reservationRepository, GuestRepository guestRepository, RoomReservationService roomReservationService) {
      this.roomRepository = roomRepository;
      this.reservationRepository = reservationRepository;
      this.guestRepository = guestRepository;
      this.roomReservationService = roomReservationService;
    }

    @Override
    public void run(String... args) throws Exception {

    List<RoomReservation> reservations = this.roomReservationService.getRoomReservationsForDate("2023-08-28");
    reservations.forEach(System.out::println);
    /*

      System.out.println("*** GUESTS ***");
      List<Guest> guests = guestRepository.findAll();
      guests.forEach(System.out::println);

      System.out.println("*** ROOMS ***");
      List<Room> rooms = roomRepository.findAll();
      Optional<Room> room = this.roomRepository.findByRoomNumberIgnoreCase("p1");
      System.out.println(room);
      rooms.forEach(System.out::println);

      System.out.println("*** RESERVATIONS ***");
      List<Reservation> reservation = this.reservationRepository.findAllByResDate(Date.valueOf(LocalDate.of(2023,8,28)));
      System.out.println(reservation);

     */
    }
} 
                                 