package dev.jmvillanueva.landonHotel.web.api;

import dev.jmvillanueva.landonHotel.data.entity.Guest;
import dev.jmvillanueva.landonHotel.data.repository.GuestRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/guests")
public class GuestApiController {

  private final GuestRepository guestRepository;

  public GuestApiController(GuestRepository guestRepository) {
    this.guestRepository = guestRepository;
  }

  @GetMapping
  public List<Guest> getAllGuests(){
    return this.guestRepository.findAll();
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public Guest createGuest(@RequestBody Guest guest){
    return this.guestRepository.save(guest);
  }

  @GetMapping("/{id}")
  public Guest getGuestById(@PathVariable("id") Long id){
    Optional<Guest> guest = this.guestRepository.findById(id);
    if (guest.isEmpty()) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Guest not found");
    }
    return guest.get();
  }

  @PutMapping("/{id}")
  public Guest updateGuest(@PathVariable("id") Long id, @RequestBody Guest guest){

    if (id != guest.getGuestId()) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Guest id not match");
    }
    return this.guestRepository.save(guest);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.RESET_CONTENT)
  public void deleteGuest(@PathVariable("id") Long id){
    this.guestRepository.deleteById(id);
  }
}
