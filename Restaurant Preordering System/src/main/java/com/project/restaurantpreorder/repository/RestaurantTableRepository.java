package com.project.restaurantpreorder.repository;

import com.project.restaurantpreorder.model.RestaurantTable;
import com.project.restaurantpreorder.model.enums.TableStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RestaurantTableRepository extends JpaRepository<RestaurantTable, Long> {
    List<RestaurantTable> findByRestaurant_AccountIdAndStatus(Long restaurantId, TableStatus status);
}
