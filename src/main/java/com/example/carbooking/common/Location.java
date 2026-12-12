
package com.example.carbooking.common;

import java.util.Objects;

import com.example.carbooking.common.error.ValidationException;

import jakarta.persistence.Embeddable;

@Embeddable
public class Location {

    private Double latitude;
    private Double longitude;

    protected Location() {
    }

    public Location(double latitude, double longitude) {

        if (latitude < -90 || latitude > 90) {
            throw new ValidationException(
                    "latitude",
                    "must be between -90 and 90"
            );
        }

        if (longitude < -180 || longitude > 180) {
            throw new ValidationException(
                    "longitude",
                    "must be between -180 and 180"
            );
        }

        this.latitude = latitude;
        this.longitude = longitude;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (!(o instanceof Location other)) {
            return false;
        }

        return Objects.equals(latitude, other.latitude)
                && Objects.equals(longitude, other.longitude);
    }

    @Override
    public int hashCode() {
        return Objects.hash(latitude, longitude);
    }

    @Override
    public String toString() {
        return "(" + latitude + ", " + longitude + ")";
    }
}
