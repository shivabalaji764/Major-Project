package com.project.restaurantpreorder.service;

import com.project.restaurantpreorder.dto.RestaurantDTO;
import com.project.restaurantpreorder.model.RestaurantProfile;
import com.project.restaurantpreorder.repository.RestaurantRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;

    public RestaurantService(RestaurantRepository restaurantRepository){
        this.restaurantRepository = restaurantRepository;
    }

    public List<RestaurantDTO> getRestaurants(){
        try{
            Double userLatitude = null, userLongitude = null;
            List<RestaurantProfile> restaurants = restaurantRepository.findAll();
            return restaurants.stream()
                    .map(r -> new RestaurantDTO(
                            r.getAccountId(),
                            r.getName(),
                            r.getDescription(),
                            r.getThumbnail(),
                            Math.round(calculateDistance(
                                    r.getLatitude(),
                                    r.getLongitude(),
                                    userLatitude,
                                    userLongitude
                            )),
                            r.getRating()
                    ))
                    .toList();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private double calculateDistance(Double lat1, Double lon1, Double lat2, Double lon2) {
        final double EARTH_RADIUS = 6371.0; // KM

        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);

        double a = Math.sin(latDistance / 2) *
                Math.sin(latDistance / 2) +
                Math.cos(Math.toRadians(lat1)) *
                        Math.cos(Math.toRadians(lat2)) *
                        Math.sin(lonDistance / 2) *
                        Math.sin(lonDistance / 2);

        double c = 2 * Math.atan2(
                Math.sqrt(a),
                Math.sqrt(1 - a)
        );

        return EARTH_RADIUS * c;
    }
}
