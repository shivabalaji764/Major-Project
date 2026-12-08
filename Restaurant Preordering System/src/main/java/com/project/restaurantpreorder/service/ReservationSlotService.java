package com.project.restaurantpreorder.service;

import com.project.restaurantpreorder.model.ReservationSlot;
import com.project.restaurantpreorder.model.RestaurantProfile;
import com.project.restaurantpreorder.repository.ReservationSlotRepository;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class ReservationSlotService {

    private final ReservationSlotRepository reservationSlotRepository;

    private static final Long slotDuration = 30L;

    public ReservationSlotService(ReservationSlotRepository reservationSlotRepository) {
        this.reservationSlotRepository = reservationSlotRepository;
    }

    public void createSlots(RestaurantProfile restaurant){
        List<ReservationSlot> slots = new ArrayList<>();

        LocalTime startTime = restaurant.getOpeningTime();
        LocalTime closingTime = restaurant.getClosingTime();

        do{
            ReservationSlot slot = ReservationSlot.builder()
                    .restaurant(restaurant)
                    .startTime(startTime)
                    .endTime(startTime.plusMinutes(slotDuration))
                    .build();
            slots.add(slot);
            startTime = startTime.plusMinutes(slotDuration);
        }while(startTime.isBefore(closingTime));

        reservationSlotRepository.saveAll(slots);
    }
}
