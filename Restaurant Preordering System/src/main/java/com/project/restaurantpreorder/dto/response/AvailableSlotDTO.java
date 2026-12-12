package com.project.restaurantpreorder.dto.response;

import lombok.*;

import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AvailableSlotDTO {
    private Long slotId;
    private LocalTime startTime;
    private LocalTime endTime;
}
