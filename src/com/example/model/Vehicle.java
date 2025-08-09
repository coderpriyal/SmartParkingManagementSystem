package com.example.model;
import java.time.LocalDateTime;

public abstract class Vehicle {
    protected String ownerName;
    protected String vehicleNumber;
    protected String mobileNumber;
    protected LocalDateTime entryTime;
    protected String vehicleType;

    public Vehicle(String ownerName, String vehicleNumber, String mobileNumber) {
        this.ownerName = ownerName;
        this.vehicleNumber = vehicleNumber;
        this.mobileNumber = mobileNumber;
        this.entryTime = LocalDateTime.now();
    }

    public abstract double calculateFee(java.time.Duration duration);

    public String getVehicleNumber() {
        return vehicleNumber;
    }
    public String getMobileNumber() {
        return mobileNumber;
    }


    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if(o instanceof Vehicle) return false;
        Vehicle v = (Vehicle) o;
        return vehicleNumber.equals(v.vehicleNumber);
    }
    @Override
    public int hashCode()
    {
        return vehicleNumber.hashCode();
    }

}
