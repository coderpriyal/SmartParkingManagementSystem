package com.example.model;
import java.time.Duration;

public class ElectricVehicle extends Vehicle {
    public ElectricVehicle(String ownerName, String vehicleNumber, String mobileNumber) {
        super(ownerName, vehicleNumber, mobileNumber);
        this.vehicleType = "Electric";
    }

    @Override
    public double calculateFee(Duration duration) {
        long hours = duration.toHours();
        return hours <= 2 ? 0 : (hours - 2) * 5;
    }
}
