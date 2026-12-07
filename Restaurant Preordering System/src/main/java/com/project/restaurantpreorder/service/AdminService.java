package com.project.restaurantpreorder.service;

import com.project.restaurantpreorder.dto.request.RestaurantRegistrationDTO;
import com.project.restaurantpreorder.model.Accounts;
import com.project.restaurantpreorder.model.RestaurantProfile;
import com.project.restaurantpreorder.model.enums.Role;
import com.project.restaurantpreorder.repository.AccountsRepository;
import com.project.restaurantpreorder.repository.RestaurantRepository;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    private final AccountsRepository accountsRepository;
    private final RestaurantRepository restaurantRepository;

    public AdminService(AccountsRepository accountsRepository, RestaurantRepository restaurantRepository){
        this.accountsRepository = accountsRepository;
        this.restaurantRepository = restaurantRepository;
    }

    public void addRestaurant(RestaurantRegistrationDTO restaurant) {
        try {
            Accounts account = restaurantRegistrationDTOToAccounts(restaurant);
            RestaurantProfile restaurantProfile = restaurantRegistrationDTOToRestaurantProfile(restaurant, account);
            accountsRepository.save(account);
            restaurantRepository.save(restaurantProfile);
        } catch (Exception e){
            throw new RuntimeException(e);
        }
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
