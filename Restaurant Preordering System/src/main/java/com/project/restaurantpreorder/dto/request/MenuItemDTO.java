package com.project.restaurantpreorder.dto.request;

import lombok.*;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MenuItemDTO {
    private String category;
    private String name;
    private Boolean veg;
    private String description;
    private BigDecimal price;
    private MultipartFile image;
}
