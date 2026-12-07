package com.project.restaurantpreorder.service;

import com.project.restaurantpreorder.dto.request.AddressDTO;
import com.project.restaurantpreorder.model.Address;
import com.project.restaurantpreorder.model.CustomerProfile;
import com.project.restaurantpreorder.repository.AddressRepository;
import com.project.restaurantpreorder.repository.CustomerRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class AddressService {

    private final JWTService jwtService;
    private final CustomerRepository customerRepository;
    private final AddressRepository addressRepository;

    public AddressService(JWTService jwtService, CustomerRepository customerRepository, AddressRepository addressRepository){
        this.jwtService = jwtService;
        this.customerRepository = customerRepository;
        this.addressRepository = addressRepository;
    }

    @Transactional
    public String addAddress(AddressDTO addressDTO, String token) {

        Long customerId = getAccountId(token);

        CustomerProfile customer = customerRepository
                .findById(customerId)
                .orElseThrow(() ->
                        new RuntimeException("User not found, Login again")
                );

        addressRepository.clearDefaultAddress(customerId);

        Address address = Address.builder()
                .latitude(addressDTO.getLatitude())
                .longitude(addressDTO.getLongitude())
                .addressLine1(addressDTO.getAddressLine1())
                .addressLine2(addressDTO.getAddressLine2())
                .city(addressDTO.getCity())
                .state(addressDTO.getState())
                .pincode(addressDTO.getPincode())
                .customerProfile(customer)
                .isDefault(true)
                .build();

        Address savedAddress = addressRepository.save(address);

        return jwtService.generateToken(
                customerId,
                jwtService.extractUserName(token),
                jwtService.extractRole(token),
                savedAddress.getId()
        );
    }

    private Long getAccountId(String authToken) {
        String token = null;
        Long customerId = null;

        if(authToken!=null && authToken.startsWith("Bearer ")){
            token =authToken.substring(7);
        }
        if(token!=null){
            customerId = jwtService.extractAccountId(token);
        }
        if(customerId==null){
            throw new RuntimeException("Error in identifying user, please login in again");
        }
        return customerId;
    }
}