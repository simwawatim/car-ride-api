
package com.example.carbooking.auth;

import com.example.carbooking.fares.RideType;
import com.example.carbooking.users.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank
        @Size(max = 100)
        String name,

        @NotBlank
        @Email
        String email,

        @NotBlank
        @Size(min = 8, max = 72)
        String password,

        @NotNull
        Role role,

        @Size(max = 30)
        String phone,

        String licenseNumber,

        String vehiclePlate,

        String vehicleModel,

        RideType vehicleType
) {
}
