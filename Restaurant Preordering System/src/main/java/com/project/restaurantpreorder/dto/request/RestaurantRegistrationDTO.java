package com.project.restaurantpreorder.dto.request;

import lombok.*;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantRegistrationDTO {
    private Long account;
    private String name;
    private String email;
    private String mobile;
    private String password;
    private String legalName;
    private String GSTNumber;
    private String FSSAILicNo;
    private String address;
    private Double longitude;
    private Double latitude;
    private LocalTime openingTime;
    private LocalTime closingTime;
    private List<DayOfWeek> openDays;
}
