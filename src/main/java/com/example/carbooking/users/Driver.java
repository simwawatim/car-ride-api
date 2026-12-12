
package com.example.carbooking.users;

import com.example.carbooking.common.Location;
import com.example.carbooking.common.error.ConflictException;
import com.example.carbooking.fares.RideType;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Entity
@DiscriminatorValue("DRIVER")
public class Driver extends User {

    @Column(name = "license_number")
    private String licenseNumber;

    @Column(name = "vehicle_plate")
    private String vehiclePlate;

    @Column(name = "vehicle_model")
    private String vehicleModel;

    @Enumerated(EnumType.STRING)
    @Column(name = "vehicle_type")
    private RideType vehicleType;

    @Enumerated(EnumType.STRING)
    @Column(name = "driver_status")
    private DriverStatus status;

    @Embedded
    @AttributeOverrides({
        @AttributeOverride(
            name = "latitude",
            column = @Column(name = "current_latitude")
        ),
        @AttributeOverride(
            name = "longitude",
            column = @Column(name = "current_longitude")
        )
    })
    private Location currentLocation;

    protected Driver() {
    }

    public Driver(
            String name,
            String email,
            String passwordHash,
            String phone,
            String licenseNumber,
            String vehiclePlate,
            String vehicleModel,
            RideType vehicleType
    ) {
        super(name, email, passwordHash, phone);

        this.licenseNumber = licenseNumber;
        this.vehiclePlate = vehiclePlate;
        this.vehicleModel = vehicleModel;
        this.vehicleType = vehicleType;
        this.status = DriverStatus.OFFLINE;
    }

    @Override
    public Role getRole() {
        return Role.DRIVER;
    }

    public void goOnline(Location location) {
        if (status == DriverStatus.ON_TRIP) {
            throw new ConflictException(
                "finish your current trip first"
            );
        }

        this.currentLocation = location;
        this.status = DriverStatus.AVAILABLE;
    }

    public void goOffline() {
        if (status == DriverStatus.ON_TRIP) {
            throw new ConflictException(
                "finish your current trip first"
            );
        }

        this.status = DriverStatus.OFFLINE;
    }

    public void startTrip() {
        if (status != DriverStatus.AVAILABLE) {
            throw new ConflictException(
                "driver must be AVAILABLE to accept a ride, "
                + "current status is " + status
            );
        }

        this.status = DriverStatus.ON_TRIP;
    }

    public void finishTrip() {
        this.status = DriverStatus.AVAILABLE;
    }

    public boolean canServe(RideType rideType) {
        return vehicleType == rideType;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public String getVehiclePlate() {
        return vehiclePlate;
    }

    public String getVehicleModel() {
        return vehicleModel;
    }

    public RideType getVehicleType() {
        return vehicleType;
    }

    public DriverStatus getStatus() {
        return status;
    }

    public Location getCurrentLocation() {
        return currentLocation;
    }
}
