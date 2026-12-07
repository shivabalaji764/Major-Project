package com.project.restaurantpreorder.dto.response;

import lombok.*;

import java.math.BigDecimal;

@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RestaurantDTO {
    private Long id;
    private String name;
    private String description;
    private String thumbnail;
    private Long distance;
    private BigDecimal rating;
}
