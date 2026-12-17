package com.example.carbooking.common.distance;
import com.example.carbooking.common.Location;
import java.math.BigDecimal;

public interface DistanceCalculator {
    
    BigDecimal distanceKm(Location from, Location to);
}
