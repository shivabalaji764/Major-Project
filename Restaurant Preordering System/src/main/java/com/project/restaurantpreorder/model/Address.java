package com.project.restaurantpreorder.model;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "address")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "account_id", nullable = false)
    private CustomerProfile customerProfile;

    @Column(name = "longitude")
    private Double longitude;

    @Column(name = "latitude")
    private Double latitude;

    @Column(name = "addressLine1", length = 100)
    private String addressLine1;

    @Column(name = "addressLine2", length = 100)
    private String addressLine2;

    @Column(name = "city", length = 30)
    private String city;

    @Column(name = "state", length = 20)
    private String state;

    @Column(name = "pincode", length = 6)
    private String pincode;

    @Column(name = "is_default", nullable = false)
    private Boolean isDefault;

    @PrePersist
    protected void onCreate(){
        this.isDefault = false;
    }
}
