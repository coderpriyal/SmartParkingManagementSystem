package com.example.user;
import com.example.model.Vehicle;
public interface UserRole {
    void parkVehicle(Vehicle vehicle);
    void unparkVehicle(String vehicleNumber);
}
