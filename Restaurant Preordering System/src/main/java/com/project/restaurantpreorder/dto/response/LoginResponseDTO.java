package com.project.restaurantpreorder.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponseDTO {
    private String bearer;
    private String role;
    private boolean isAddressAvailable;
}
