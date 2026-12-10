package com.project.restaurantpreorder.repository;

import com.project.restaurantpreorder.model.RestaurantTable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestaurantTableRepository extends JpaRepository<RestaurantTable, Long> {
}
