package com.project.restaurantpreorder.service;

import com.project.restaurantpreorder.model.Reservation;
import com.project.restaurantpreorder.model.RestaurantTable;
import com.project.restaurantpreorder.model.TableAllocation;
import com.project.restaurantpreorder.model.enums.ReservationStatus;
import com.project.restaurantpreorder.model.enums.TableStatus;
import com.project.restaurantpreorder.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class ReservationService {
    private final JWTService jWTService;
    private final ReservationRepository reservationRepository;
    private final TableAllocationService tableAllocationService;
    private final CustomerRepository customerRepository;
    private final RestaurantRepository restaurantRepository;
    private final ReservationSlotRepository reservationSlotRepository;
    private final TableAllocationRepository tableAllocationRepository;

    public ReservationService(JWTService jWTService, ReservationRepository reservationRepository, TableAllocationService tableAllocationService, CustomerRepository customerRepository, RestaurantRepository restaurantRepository, ReservationSlotRepository reservationSlotRepository, TableAllocationRepository tableAllocationRepository) {
        this.jWTService = jWTService;
        this.reservationRepository = reservationRepository;
        this.tableAllocationService = tableAllocationService;
        this.customerRepository = customerRepository;
        this.restaurantRepository = restaurantRepository;
        this.reservationSlotRepository = reservationSlotRepository;
        this.tableAllocationRepository = tableAllocationRepository;
    }

    @Transactional
    public List<Integer> reserveTable(String bearer, Long restaurantId, Long slotId, LocalDate date, int guests) {
        Long customerId = jWTService.getAccountId(bearer);
        List<RestaurantTable> unOccupiedTables =
                reservationRepository.findUnoccupiedTables(
                        restaurantId,
                        date,
                        slotId,
                        TableStatus.ACTIVE,
                        List.of(
                                ReservationStatus.PENDING,
                                ReservationStatus.CONFIRMED
                        )
                );

        List<RestaurantTable> allocatedTables =
                tableAllocationService.findBestFit(unOccupiedTables, guests);

        Reservation reservation = Reservation
                .builder()
                .reservationDate(date)
                .createdAt(LocalDateTime.now())
                .customer(customerRepository.getReferenceById(customerId))
                .restaurant(restaurantRepository.getReferenceById(restaurantId))
                .slot(reservationSlotRepository.getReferenceById(slotId))
                .visitorCount(guests)
                .status(ReservationStatus.PENDING)
                .build();

        reservationRepository.save(reservation);

        List<TableAllocation> tables = new ArrayList<>();
        for(RestaurantTable table: allocatedTables){
            TableAllocation tableAllocation = new TableAllocation();
            tableAllocation.setRestaurantTable(table);
            tableAllocation.setReservation(reservation);
            tableAllocationRepository.save(tableAllocation);
            tables.add(tableAllocation);
        }

        reservation.setAllocations(tables);
        reservation.setStatus(ReservationStatus.CONFIRMED);

        return allocatedTables
                .stream()
                .map(RestaurantTable::getTableNumber)
                .toList();
    }
}
