package dev.jmvillanueva.landonHotel.web.controller;

import dev.jmvillanueva.landonHotel.service.RoomReservationService;
import io.micrometer.common.util.StringUtils;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Date;
import java.text.SimpleDateFormat;

@Controller
@RequestMapping("/occupancy")
public class OccupancyController {

  private final RoomReservationService service;

  public OccupancyController(RoomReservationService service) {
    this.service = service;
  }

  @GetMapping
  public String getOccupancy(Model model, @RequestParam(value = "date", required = false) String dateString) {
    Date date = new Date();
    if (StringUtils.isNotBlank(dateString)) {
      try {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        date = format.parse(dateString);
      } catch (Exception e) {
        e.printStackTrace();
      }
    }
    model.addAttribute("date",date);
    model.addAttribute("reservations",this.service.getRoomReservationsForDate(dateString));
    return "occupancy";
  }

}
