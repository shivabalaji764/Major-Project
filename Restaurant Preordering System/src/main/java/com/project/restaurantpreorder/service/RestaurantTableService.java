package com.project.restaurantpreorder.service;

import com.project.restaurantpreorder.dto.request.RestaurantTableDTO;
import com.project.restaurantpreorder.model.RestaurantTable;
import com.project.restaurantpreorder.repository.RestaurantRepository;
import com.project.restaurantpreorder.repository.RestaurantTableRepository;
import org.springframework.stereotype.Service;

@Service
public class RestaurantTableService {

    private final RestaurantTableRepository restaurantTableRepository;
    private final JWTService jWTService;
    private final RestaurantRepository restaurantRepository;

    public RestaurantTableService(RestaurantTableRepository restaurantTableRepository, JWTService jWTService, RestaurantRepository restaurantRepository) {
        this.restaurantTableRepository = restaurantTableRepository;
        this.jWTService = jWTService;
        this.restaurantRepository = restaurantRepository;
    }

    public Long addTable(String bearer, RestaurantTableDTO tableDTO) {
        Long restaurantId = jWTService.getAccountId(bearer);
        RestaurantTable table = RestaurantTable.builder()
                .restaurant(restaurantRepository.getReferenceById(restaurantId))
                .tableNumber(tableDTO.getTableNumber())
                .tableCapacity(tableDTO.getCapacity())
                .section(tableDTO.getSection())
                .build();
        RestaurantTable result = restaurantTableRepository.save(table);

        return table.getTableId();
    }
}
