package com.project.restaurantpreorder.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.ArrayList;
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

    @Column(name = "gst_number", nullable = false, length = 15)
    private String GSTNumber;

    @Column(name = "fssai_lic_no", nullable = false, length = 14)
    private String FSSAILicNo;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "thumbnail")
    private String thumbnail;

    @Column(name = "images", columnDefinition = "text[]")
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

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(name = "open_days", columnDefinition = "text[]", nullable = false)
    private List<DayOfWeek> openDays;

    @Column(name = "rating")
    private BigDecimal rating;

    @OneToMany(mappedBy = "restaurant", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MenuItem> menuItems = new ArrayList<>();

    @OneToMany(mappedBy = "restaurant", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<RestaurantTable> tables = new ArrayList<>();

    @PrePersist
    protected void onCreate(){
        rating = new BigDecimal(0);
    }
}
