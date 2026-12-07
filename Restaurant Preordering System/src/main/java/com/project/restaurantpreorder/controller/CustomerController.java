package com.project.restaurantpreorder.controller;

import com.project.restaurantpreorder.dto.request.AddressDTO;
import com.project.restaurantpreorder.dto.response.RestaurantDTO;
import com.project.restaurantpreorder.service.AddressService;
import com.project.restaurantpreorder.service.RestaurantService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    private final AddressService addressService;
    private final RestaurantService restaurantService;

    public CustomerController(AddressService addressService, RestaurantService restaurantService){
        this.addressService = addressService;
        this.restaurantService = restaurantService;
    }

    @PostMapping("/addaddress")
    public ResponseEntity<?> addAddress(AddressDTO address, HttpServletRequest request){
        try{
            String bearer = addressService.addAddress(address, request.getHeader("Authorization"));
            HttpHeaders headers = new HttpHeaders();
            headers.setBearerAuth(bearer);
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .headers(headers)
                    .build();
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .build();
        }
    }

    @GetMapping("/getRestaurants")
    public ResponseEntity<?> getRestaurants(HttpServletRequest request){
        try {
            List<RestaurantDTO> restaurants = restaurantService.getRestaurants(request.getHeader("Authorization"));
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(restaurants);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
