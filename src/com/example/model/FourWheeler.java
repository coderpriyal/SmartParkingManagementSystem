package com.example.model;
import java.time.Duration;

public class FourWheeler extends Vehicle {
    public FourWheeler(String ownerName, String vehicleNumber, String mobileNumber) {
        super(ownerName, vehicleNumber, mobileNumber);
        this.vehicleType = "FourWheeler";
    }

    @Override
    public double calculateFee(Duration duration) {
        long hours = duration.toHours();
        return hours <= 1 ? 20 : 20 + (hours - 1) * 10;
    }
}
