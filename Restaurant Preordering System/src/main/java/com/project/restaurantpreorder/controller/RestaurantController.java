package com.project.restaurantpreorder.controller;

import com.project.restaurantpreorder.service.RestaurantService;
import org.springframework.stereotype.Service;

@Service
public class RestaurantController {

    private final RestaurantService restaurantService;

    public RestaurantController(RestaurantService restaurantService){
        this.restaurantService = restaurantService;
    }
}
