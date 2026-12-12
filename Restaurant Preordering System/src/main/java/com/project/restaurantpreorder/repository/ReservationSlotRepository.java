package com.project.restaurantpreorder.repository;

import com.project.restaurantpreorder.model.ReservationSlot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReservationSlotRepository extends JpaRepository<ReservationSlot, Long> {
    List<ReservationSlot> findByRestaurant_AccountIdAndActiveTrueOrderByStartTime(Long restaurantId);
}
