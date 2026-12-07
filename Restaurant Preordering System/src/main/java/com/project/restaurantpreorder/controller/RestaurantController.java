package com.project.restaurantpreorder.controller;

import com.project.restaurantpreorder.dto.request.MenuItemDTO;
import com.project.restaurantpreorder.service.MenuItemService;
import com.project.restaurantpreorder.service.RestaurantService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Service
@RequestMapping("/api/restaurant")
public class RestaurantController {

    private final RestaurantService restaurantService;
    private final MenuItemService menuItemService;


    public RestaurantController(RestaurantService restaurantService, MenuItemService menuItemService){
        this.restaurantService = restaurantService;
        this.menuItemService = menuItemService;
    }

    @PostMapping("/addmenuitem")
    public ResponseEntity<?> addMenuItem(HttpServletRequest request, MenuItemDTO item){
        try{
            Long id = menuItemService.addMenuItem(request.getHeader("Authorization"), item);
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(id);
        } catch (Exception e){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .build();
        }
    }
}
