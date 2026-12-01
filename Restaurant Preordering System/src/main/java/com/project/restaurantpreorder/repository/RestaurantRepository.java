package com.project.restaurantpreorder.repository;

import com.project.restaurantpreorder.dto.RestaurantDTO;
import com.project.restaurantpreorder.model.RestaurantProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RestaurantRepository extends JpaRepository<RestaurantProfile, Long> {

}
