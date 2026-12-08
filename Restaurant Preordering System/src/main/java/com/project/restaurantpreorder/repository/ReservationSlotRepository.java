package com.project.restaurantpreorder.repository;

import com.project.restaurantpreorder.model.ReservationSlot;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationSlotRepository extends JpaRepository<ReservationSlot, Long> {
}
