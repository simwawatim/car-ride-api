package com.example.carbooking.users;

import java.time.Instant;

import com.example.carbooking.common.Location;
import com.example.carbooking.fares.RideType;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record UserResponse(
        Long id,
        String name,
        String email,
        String phone,
        Role role,
        Instant createdAt,
        DriverDetails driver
) {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public record DriverDetails(
            String licenseNumber,
            String vehiclePlate,
            String vehicleModel,
            RideType vehicleType,
            DriverStatus status,
            Location currentLocation
    ) {
    }

    public static UserResponse from(User user) {

        DriverDetails details = null;

        if (user instanceof Driver driver) {

            details = new DriverDetails(
                    driver.getLicenseNumber(),
                    driver.getVehiclePlate(),
                    driver.getVehicleModel(),
                    driver.getVehicleType(),
                    driver.getStatus(),
                    driver.getCurrentLocation()
            );
        }

        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone(),
                user.getRole(),
                user.getCreatedAt(),
                details
        );
    }
}