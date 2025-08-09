package com.example.user;
import com.example.model.Vehicle;
import com.example.service.ParkingLotManager;

public class AdminUser implements UserRole {
    private ParkingLotManager manager;

    public AdminUser(ParkingLotManager manager) {
        this.manager = manager;
    }

    @Override
    public void parkVehicle(Vehicle vehicle) {
        System.out.println("Admins can't park vehicles.");
    }

    @Override
    public void unparkVehicle(String vehicleNumber) {
        System.out.println("Admins can't unpark vehicles.");
    }

    public void viewAllParkedVehicles() {
        manager.viewAllParkedVehicles();
    }

    public void generateReport() {
        manager.generateReport();
    }
}

