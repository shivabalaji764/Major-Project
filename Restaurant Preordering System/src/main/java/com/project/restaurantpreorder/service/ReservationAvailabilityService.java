
package com.project.restaurantpreorder.service;

import com.project.restaurantpreorder.dto.projection.OccupiedTableProjection;
import com.project.restaurantpreorder.dto.response.AvailableSlotDTO;
import com.project.restaurantpreorder.model.*;
import com.project.restaurantpreorder.model.enums.ReservationStatus;
import com.project.restaurantpreorder.model.enums.TableStatus;
import com.project.restaurantpreorder.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ReservationAvailabilityService {

    private final RestaurantRepository restaurantRepository;
    private final ReservationSlotRepository slotRepository;
    private final RestaurantTableRepository tableRepository;
    private final ReservationRepository reservationRepository;
    private final TableAllocationService allocationService;

    public ReservationAvailabilityService(
            RestaurantRepository restaurantRepository,
            ReservationSlotRepository slotRepository,
            RestaurantTableRepository tableRepository,
            ReservationRepository reservationRepository,
            TableAllocationService allocationService
    ) {
        this.restaurantRepository = restaurantRepository;
        this.slotRepository = slotRepository;
        this.tableRepository = tableRepository;
        this.reservationRepository = reservationRepository;
        this.allocationService = allocationService;
    }

    @Transactional(readOnly = true)
    public List<AvailableSlotDTO> getAvailableSlots(Long restaurantId, LocalDate date, int guestCount) {
        if (guestCount <= 0) {
            throw new IllegalArgumentException(
                    "Guest count must be greater than zero"
            );
        }

        if (date == null || date.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Invalid reservation date"
            );
        }

        RestaurantProfile restaurant = restaurantRepository
                .findById(restaurantId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Restaurant not found"
                        )
                );

        if (!restaurant.getOpenDays().contains(date.getDayOfWeek())) {
            return List.of();
        }

        List<ReservationSlot> slots =
                slotRepository.findByRestaurant_AccountIdAndActiveTrueOrderByStartTime(restaurantId);

        List<RestaurantTable> tables =
                tableRepository.findByRestaurant_AccountIdAndStatus(restaurantId, TableStatus.ACTIVE);

        if (slots.isEmpty() || tables.isEmpty()) {
            return List.of();
        }

        List<OccupiedTableProjection> occupied =
                reservationRepository.findOccupiedTables(
                        restaurantId,
                        date,
                        List.of(
                                ReservationStatus.PENDING,
                                ReservationStatus.CONFIRMED
                        )
                );

        //Group occupied slots and occupied tables
        Map<Long, Set<Long>> occupiedBySlot =
                occupied.stream().collect(
                        Collectors.groupingBy(
                                OccupiedTableProjection::getSlotId,
                                Collectors.mapping(
                                        OccupiedTableProjection::getTableId,
                                        Collectors.toSet()
                                )
                        )
                );

        List<AvailableSlotDTO> result = new ArrayList<>();

        for (ReservationSlot slot : slots) {

            Set<Long> occupiedTableIds =
                    occupiedBySlot.getOrDefault(
                            slot.getId(),
                            Collections.emptySet()
                    );

            List<RestaurantTable> availableTables =
                    tables.stream()
                            .filter(table ->
                                    !occupiedTableIds.contains(
                                            table.getTableId()
                                    )
                            )
                            .toList();

            List<RestaurantTable> allocation = allocationService.findBestFit(availableTables, guestCount);

            if (!allocation.isEmpty()) {
                result.add(new AvailableSlotDTO(
                        slot.getId(),
                        slot.getStartTime(),
                        slot.getEndTime()
                ));
            }
        }

        return result;
    }
}
