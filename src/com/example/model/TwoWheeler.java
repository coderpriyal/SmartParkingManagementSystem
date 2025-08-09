package com.example.model;
import java.time.Duration;
public class TwoWheeler extends Vehicle {
    public TwoWheeler(String ownerName, String vehicleNumber, String mobileNumber) {
        super(ownerName, vehicleNumber, mobileNumber);
        this.vehicleType = "TwoWheeler";
    }

    @Override
    public double calculateFee(Duration duration) {
        long hours = duration.toHours();
        return hours <= 1 ? 10 : 10 + (hours - 1) * 5;
    }
}
