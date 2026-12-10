package com.project.restaurantpreorder.dto.request;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RestaurantTableDTO {
    private Integer tableNumber;
    private Integer capacity;
    private String section;
}
