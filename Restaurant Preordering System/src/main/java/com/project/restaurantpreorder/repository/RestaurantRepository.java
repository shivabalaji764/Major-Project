package com.project.restaurantpreorder.repository;

import com.project.restaurantpreorder.model.RestaurantProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RestaurantRepository extends JpaRepository<RestaurantProfile, Long> {

}
