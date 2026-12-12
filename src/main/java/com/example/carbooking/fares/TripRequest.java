package com.example.carbooking.fares;

import com.example.carbooking.common.LocationRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record TripRequest(
        @Valid @NotNull LocationRequest pickup,
        @Valid @NotNull LocationRequest dropoff,
        @NotNull RideType rideType) {
}