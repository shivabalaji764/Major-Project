package com.project.restaurantpreorder.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "restaurant_profile")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RestaurantProfile {
    @Id
    @Column(name = "account_id")
    private Long accountId;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "account_id")
    private Accounts account;

    @Column(name = "name", nullable = false, length = 100)
    private String name;
}
