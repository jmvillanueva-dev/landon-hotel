package dev.jmvillanueva.landonHotel.data.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.ToString;

import java.sql.Date;

@Entity
@Table (name = "reservations")
@Data @ToString
public class Reservation {

  @Id
  @Column(name = "reservation_id")
  @GeneratedValue(strategy = GenerationType.AUTO)
  private Long reservationId;

  @Column(name = "room_id")
  private long roomId;
  @Column(name = "guest_id")
  private long guestId;
  @Column(name = "res_date")
  private Date resDate;
}
