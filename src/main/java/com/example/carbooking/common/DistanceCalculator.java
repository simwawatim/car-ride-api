package com.example.carbooking.common;

import java.math.BigDecimal;

public interface DistanceCalculator {
    
    BigDecimal distanceKm(Location from, Location to);
}
