package dev.jmvillanueva.landonHotel.data.repository;

import dev.jmvillanueva.landonHotel.data.entity.Guest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuestRepository extends JpaRepository<Guest, Long> {


}
