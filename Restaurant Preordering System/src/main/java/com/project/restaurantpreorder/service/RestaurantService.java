package com.project.restaurantpreorder.service;

import com.project.restaurantpreorder.dto.projection.AddressLocationProjection;
import com.project.restaurantpreorder.dto.request.RestaurantRegistrationDTO;
import com.project.restaurantpreorder.dto.response.RestaurantDTO;
import com.project.restaurantpreorder.model.Accounts;
import com.project.restaurantpreorder.model.RestaurantProfile;
import com.project.restaurantpreorder.model.enums.Role;
import com.project.restaurantpreorder.repository.AccountsRepository;
import com.project.restaurantpreorder.repository.AddressRepository;
import com.project.restaurantpreorder.repository.RestaurantRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;
    private final JWTService jwtService;
    private final AddressRepository addressRepository;
    private final AccountsRepository accountsRepository;
    private final ReservationSlotService reservationSlotService;

    public RestaurantService(RestaurantRepository restaurantRepository, JWTService jwtService, AddressRepository addressRepository, AccountsRepository accountsRepository, ReservationSlotService reservationSlotService){
        this.restaurantRepository = restaurantRepository;
        this.jwtService = jwtService;
        this.addressRepository = addressRepository;
        this.accountsRepository = accountsRepository;
        this.reservationSlotService = reservationSlotService;
    }

    @Transactional
    public void addRestaurant(RestaurantRegistrationDTO restaurant) {
        try {
            Accounts account = restaurantRegistrationDTOToAccounts(restaurant);
            RestaurantProfile restaurantProfile = restaurantRegistrationDTOToRestaurantProfile(restaurant, account);
            accountsRepository.save(account);
            RestaurantProfile result = restaurantRepository.save(restaurantProfile);
            reservationSlotService.createSlots(result);
        } catch (Exception e){
            throw new RuntimeException(e);
        }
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

    private Accounts restaurantRegistrationDTOToAccounts(RestaurantRegistrationDTO restaurant) {
        return Accounts.builder()
                .email(restaurant.getEmail())
                .mobile(restaurant.getMobile())
                .password(restaurant.getPassword())
                .role(Role.Restaurant)
                .build();
    }

    private RestaurantProfile restaurantRegistrationDTOToRestaurantProfile(RestaurantRegistrationDTO restaurant, Accounts account) {
        return RestaurantProfile.builder()
                .account(account)
                .accountId(account.getId())
                .name(restaurant.getName())
                .address(restaurant.getAddress())
                .closingTime(restaurant.getClosingTime())
                .FSSAILicNo(restaurant.getFSSAILicNo())
                .GSTNumber(restaurant.getGSTNumber())
                .latitude(restaurant.getLatitude())
                .longitude(restaurant.getLongitude())
                .legalName(restaurant.getLegalName())
                .openDays(restaurant.getOpenDays())
                .build();
    }
}
