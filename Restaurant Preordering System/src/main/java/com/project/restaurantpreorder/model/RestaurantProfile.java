package com.project.restaurantpreorder.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;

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

    @Column(name = "legal_name", nullable = false, length = 100)
    private String legalName;

    @Column(name = "GST_Number", nullable = false)
    private Long GSTNumber;

    @Column(name = "FSSAI_Lic_No", nullable = false)
    private Long FSSAILicNo;


    @Column(name = "thumbnail")
    private String thumbnail;

    @Column(name = "images")
    private List<String> images;

    @Column(name = "address", nullable = false)
    private String address;

    @Column(name = "longitude", nullable = false)
    private Double longitude;

    @Column(name = "latitude", nullable = false)
    private Double latitude;

    @Column(name = "opening_time", nullable = false)
    private LocalTime openingTime;

    @Column(name = "closing_time", nullable = false)
    private LocalTime closingTime;

    @SuppressWarnings("JpaAttributeTypeInspection")
    @Column(columnDefinition = "text[]", name = "open_days", nullable = false)
    private DayOfWeek[] openDays;
}
