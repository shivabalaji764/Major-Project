package com.project.restaurantpreorder.model;

import com.project.restaurantpreorder.model.enums.TableStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "restaurant_table",
        uniqueConstraints = @UniqueConstraint(columnNames = {"account_id", "table_number"})
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantTable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "table_id")
    private Long tableId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id", nullable = false)
    private RestaurantProfile restaurant;

    @Column(name = "table_number", nullable = false)
    private Integer tableNumber;

    @Column(name = "table_capacity", nullable = false)
    private Integer tableCapacity;

    private String section;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TableStatus status;

    @PrePersist
    protected void onCreate(){
        status = TableStatus.ACTIVE;
    }
}
