package com.project.restaurantpreorder.controller;

import com.project.restaurantpreorder.dto.request.RestaurantRegistrationDTO;
import com.project.restaurantpreorder.service.RestaurantService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api/admin")
public class AdminController {

    private static final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
    private final RestaurantService restaurantService;

    public AdminController(RestaurantService restaurantService){
        this.restaurantService = restaurantService;
    }

    @PostMapping("/addrestaurant")
    public ResponseEntity<?> addRestaurant(@RequestBody RestaurantRegistrationDTO account){
        try{
            account.setPassword(encoder.encode(account.getPassword()));
            restaurantService.addRestaurant(account);
            return ResponseEntity.ok().build();
        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}
