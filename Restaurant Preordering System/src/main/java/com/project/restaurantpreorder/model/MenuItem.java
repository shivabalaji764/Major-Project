package com.project.restaurantpreorder.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "menu_item")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MenuItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(nullable = false, length = 30)
    @Size(min = 2)
    private String category;

    @Column(nullable = false, length = 30)
    @Size(min = 2)
    private String name;

    @Column(nullable = false)
    private Boolean veg;

    @Column(nullable = false)
    @Size(min = 10)
    private String description;

    @Column(nullable = false)
    private Double price;

    @Column(name = "image")
    private String image;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id")
    RestaurantProfile restaurant;
}
