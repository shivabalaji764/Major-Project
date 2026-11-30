package com.project.restaurantpreorder.dto;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantRegistrationDTO {
    private String name;
    private String mobile;
    private String email;
    private String password;
}
