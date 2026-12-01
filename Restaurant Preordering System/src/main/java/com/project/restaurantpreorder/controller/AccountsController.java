package com.project.restaurantpreorder.controller;

import com.project.restaurantpreorder.dto.LoginDTO;
import com.project.restaurantpreorder.dto.RegistrationDTO;
import com.project.restaurantpreorder.dto.RestaurantDTO;
import com.project.restaurantpreorder.service.AccountsService;
import com.project.restaurantpreorder.service.RestaurantService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class AccountsController {

    private final AccountsService accountsService;
    private final RestaurantService restaurantService;

    private static final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    public AccountsController(AccountsService accountsService, RestaurantService restaurantService){
        this.accountsService = accountsService;
        this.restaurantService = restaurantService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegistrationDTO account){
        try {
            account.setPassword(encoder.encode(account.getPassword()));
            accountsService.register(account);
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body("Registration successful");
        } catch (Exception exception){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(exception.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO account){
        try{
            String bearer = accountsService.verify(account);

            HttpHeaders headers = new HttpHeaders();
            headers.setBearerAuth(bearer);

            List<RestaurantDTO> restaurants = restaurantService.getRestaurants();

            return ResponseEntity
                    .status(200)
                    .headers(headers)
                    .build();
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }
}
