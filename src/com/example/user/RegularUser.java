package com.example.user;
import com.example.model.Vehicle;
import com.example.service.ParkingLotManager;

public class RegularUser implements UserRole {
    private ParkingLotManager manager;

    public RegularUser(ParkingLotManager manager) {
        this.manager = manager;
    }

    @Override
    public void parkVehicle(Vehicle vehicle) {
        try {
            manager.parkVehicle(vehicle);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    @Override
    public void unparkVehicle(String vehicleNumber) {
        try {
            manager.unparkVehicle(vehicleNumber);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

