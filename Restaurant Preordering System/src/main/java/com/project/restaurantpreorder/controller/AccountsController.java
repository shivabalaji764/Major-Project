package com.project.restaurantpreorder.controller;

import com.project.restaurantpreorder.dto.request.LoginDTO;
import com.project.restaurantpreorder.dto.response.LoginResponseDTO;
import com.project.restaurantpreorder.dto.request.RegistrationDTO;
import com.project.restaurantpreorder.service.AccountsService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api")
public class AccountsController {

    private final AccountsService accountsService;

    private static final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    public AccountsController(AccountsService accountsService){
        this.accountsService = accountsService;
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
            System.out.println("login is called");
            LoginResponseDTO loginResponseDTO= accountsService.verify(account);

            HttpHeaders headers = new HttpHeaders();
            headers.setBearerAuth(loginResponseDTO.getBearer());
            headers.set("X-User-Role", loginResponseDTO.getRole());

            if(loginResponseDTO.getRole().equals("Customer")){
                if(!loginResponseDTO.isAddressAvailable()){
                    return ResponseEntity
                            .status(HttpStatus.PARTIAL_CONTENT)
                            .headers(headers)
                            .body("Address is required");
                }
                return ResponseEntity
                        .status(200)
                        .headers(headers)
                        .build();
            }
            return ResponseEntity
                    .status(200)
                    .headers(headers)
                    .build();
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }
}
