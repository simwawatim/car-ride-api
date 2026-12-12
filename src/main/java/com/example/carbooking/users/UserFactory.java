package com.example.carbooking.users;

import java.util.Map;
import java.util.TreeMap;

import org.springframework.stereotype.Component;

import com.example.carbooking.auth.RegisterRequest;
import com.example.carbooking.common.error.ValidationException;

@Component
public class UserFactory {

    public User create(RegisterRequest request, String email, String passwordHash) {
        String name = request.name().trim();
        return switch (request.role()) {
            case PASSENGER -> new Passenger(name, email, passwordHash,
                    request.phone());
            case DRIVER -> createDriver(request, name, email, passwordHash);
        };
    }

    private Driver createDriver(RegisterRequest request, String name, String email, String passwordHash) {
        Map<String, String> errors = new TreeMap<>();
        if (isBlank(request.licenseNumber())) {
            errors.put("license_number", "is required for drivers");
        }
        if (isBlank(request.vehiclePlate())) {
            errors.put("vehicle_plate", "is required for drivers");
        }
        if (request.vehicleType() == null) {
            errors.put("vehicle_type", "is required for drivers");
        }
        if (!errors.isEmpty()) {
            throw new ValidationException(errors);
        }
        return new Driver(name, email, passwordHash, request.phone(),
                request.licenseNumber().trim(),
                request.vehiclePlate().trim().toUpperCase(),
                request.vehicleModel(), request.vehicleType());
    }

    private static boolean isBlank(String value) {
        return value == null || value.isBlank();
    }

}
