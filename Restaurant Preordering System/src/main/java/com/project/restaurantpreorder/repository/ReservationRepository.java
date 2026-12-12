package com.project.restaurantpreorder.repository;

import com.project.restaurantpreorder.dto.projection.OccupiedTableProjection;
import com.project.restaurantpreorder.model.Reservation;
import com.project.restaurantpreorder.model.RestaurantTable;
import com.project.restaurantpreorder.model.enums.ReservationStatus;
import com.project.restaurantpreorder.model.enums.TableStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    @Query("""
        SELECT
            r.slot.id AS slotId,
            a.restaurantTable.tableId AS tableId
        FROM Reservation r
        JOIN r.allocations a
        WHERE r.restaurant.accountId = :restaurantId
          AND r.reservationDate = :date
          AND r.status IN :statuses
    """)
    List<OccupiedTableProjection> findOccupiedTables(
            @Param("restaurantId") Long restaurantId,
            @Param("date") LocalDate date,
            @Param("statuses") Collection<ReservationStatus> statuses
    );


    @Query("""
    SELECT t
    FROM RestaurantTable t
    WHERE t.restaurant.accountId = :restaurantId
      AND t.status = :status
      AND NOT EXISTS (
          SELECT a.id
          FROM TableAllocation a
          JOIN a.reservation r
          WHERE a.restaurantTable = t
            AND r.reservationDate = :date
            AND r.slot.id = :slotId
            AND r.status IN :statuses
      )
""")
    List<RestaurantTable> findUnoccupiedTables(
            @Param("restaurantId") Long restaurantId,
            @Param("date") LocalDate date,
            @Param("slotId") Long slotId,
            @Param("status") TableStatus status,
            @Param("statuses") Collection<ReservationStatus> statuses
    );


}
