package com.project.restaurantpreorder.dto.request;


import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddressDTO {
    private Double longitude;
    private Double latitude;
    private String addressLine1;
    private String addressLine2;
    private String city;
    private String state;
    private String pincode;
}
