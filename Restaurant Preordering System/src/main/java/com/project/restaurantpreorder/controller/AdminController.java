package com.project.restaurantpreorder.controller;

import com.project.restaurantpreorder.dto.RestaurantRegistrationDTO;
import com.project.restaurantpreorder.service.AdminService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService){
        this.adminService = adminService;
    }

    @PostMapping("/addrestaurant")
    public ResponseEntity<?> addRestaurant(@RequestBody RestaurantRegistrationDTO account){
        try{
            adminService.addRestaurant(account);
            return ResponseEntity.ok().build();
        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}
