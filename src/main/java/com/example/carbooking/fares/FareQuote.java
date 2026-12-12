package com.example.carbooking.fares;

import java.math.BigDecimal;

public record FareQuote(RideType rideType, BigDecimal distanceKm, BigDecimal fare, String currency) {
}