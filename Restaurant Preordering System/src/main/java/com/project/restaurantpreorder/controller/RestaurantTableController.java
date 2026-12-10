package com.project.restaurantpreorder.controller;

import com.project.restaurantpreorder.dto.request.RestaurantTableDTO;
import com.project.restaurantpreorder.service.RestaurantTableService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/table")
public class RestaurantTableController {

    private final RestaurantTableService restaurantTableService;

    public RestaurantTableController(RestaurantTableService restaurantTableService) {
        this.restaurantTableService = restaurantTableService;
    }

    @PostMapping("/add")
    public ResponseEntity<?> addTable(HttpServletRequest request, RestaurantTableDTO table){
        try{
            String bearer = request.getHeader("Authorization");
            Long tableNumber = restaurantTableService.addTable(bearer, table);
            return ResponseEntity.ok(tableNumber);
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }
}
