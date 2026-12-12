package com.project.restaurantpreorder.controller;

import com.project.restaurantpreorder.service.ReservationService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reservation")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @PostMapping("/reserve/{restaurantId}")
    public ResponseEntity<?> reserveTable(
            HttpServletRequest request,
            @RequestParam Long slotId,
            @RequestParam LocalDate date,
            @RequestParam Integer guests,
            @PathVariable Long restaurantId
    ){
        try {
            String bearer = request.getHeader("Authorization");
            List<Integer> table = reservationService.reserveTable(bearer, restaurantId, slotId, date, guests);
            return ResponseEntity.ok(table);
        } catch (Exception e){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }
}
