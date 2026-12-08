package com.project.restaurantpreorder.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(
        name = "table_allocation",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {
                                "reservation_id",
                                "restaurant_table_id"
                        }
                )
        }
)
@Getter
@Setter
public class TableAllocation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "reservation_id", nullable = false)
    private Reservation reservation;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "restaurant_table_id", nullable = false)
    private RestaurantTable restaurantTable;
}
