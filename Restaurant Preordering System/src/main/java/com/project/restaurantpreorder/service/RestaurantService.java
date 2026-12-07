package com.project.restaurantpreorder.service;

import com.project.restaurantpreorder.dto.projection.AddressLocationProjection;
import com.project.restaurantpreorder.dto.response.RestaurantDTO;
import com.project.restaurantpreorder.model.RestaurantProfile;
import com.project.restaurantpreorder.repository.AddressRepository;
import com.project.restaurantpreorder.repository.RestaurantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;
    private final JWTService jwtService;
    private final AddressRepository addressRepository;

    public RestaurantService(RestaurantRepository restaurantRepository, JWTService jwtService, AddressRepository addressRepository){
        this.restaurantRepository = restaurantRepository;
        this.jwtService = jwtService;
        this.addressRepository = addressRepository;
    }

    public List<RestaurantDTO> getRestaurants(String token){
        try{
            Long addressId = getAddressId(token);
            AddressLocationProjection address = addressRepository
                    .findAddressById(addressId)
                    .orElseThrow(()->
                            new RuntimeException("Address not found")
                    );
            Double userLatitude = address.getLatitude(), userLongitude = address.getLongitude();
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

    private Long getAddressId(String authToken) {
        String token = null;
        Long addressId = null;

        if(authToken!=null && authToken.startsWith("Bearer ")){
            token = authToken.substring(7);
        }
        if(token!=null){
            addressId = jwtService.extractAddressId(token);
        }
        if(addressId==null){
            throw new RuntimeException("Add/Select Default address");
        }
        return addressId;
    }

    private double calculateDistance(Double lat1, Double lon1, Double lat2, Double lon2) {
        final double EARTH_RADIUS = 6371.0;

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
