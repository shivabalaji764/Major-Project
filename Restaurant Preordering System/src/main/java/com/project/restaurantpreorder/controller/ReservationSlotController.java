package com.project.restaurantpreorder.controller;

import com.project.restaurantpreorder.dto.response.AvailableSlotDTO;
import com.project.restaurantpreorder.service.ReservationAvailabilityService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/slots")
public class ReservationSlotController {
    private final ReservationAvailabilityService reservationAvailabilityService;

    public ReservationSlotController(ReservationAvailabilityService reservationAvailabilityService) {
        this.reservationAvailabilityService = reservationAvailabilityService;
    }

    @GetMapping("/{restaurantId}/getavailableslots")
    public ResponseEntity<?> getAvailableSlots(
            HttpServletRequest request,
            @RequestParam LocalDate date,
            @RequestParam Integer guests,
            @PathVariable Long restaurantId) {
        try {
            List<AvailableSlotDTO> availableSlots = reservationAvailabilityService.getAvailableSlots(restaurantId, date, guests);
            if(availableSlots.isEmpty()){
                return ResponseEntity
                        .status(HttpStatus.NOT_FOUND)
                        .body("No available slots for the given date and guests");
            }
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(availableSlots);
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }
}
