package com.example.model;

import java.time.LocalDateTime;

public class ParkingDetails {
    private Vehicle vehicle;
    private String slotId;
    private LocalDateTime exitTime;
    private double fee;

    public ParkingDetails(Vehicle vehicle, String slotId)
    {
        this.vehicle = vehicle;
        this.slotId = slotId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public String getSlotId() {
        return slotId;
    }
    public void setExitTime(LocalDateTime exitTime)
    {
        this.exitTime = exitTime;
    }
    public void setFee(double fee)
    {
        this.fee = fee;
    }
}
