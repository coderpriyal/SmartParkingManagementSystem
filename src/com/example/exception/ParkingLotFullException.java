package com.example.exception;

public class ParkingLotFullException extends RuntimeException {
    public ParkingLotFullException() {
        super("Parking Lot is Full.");
    }
}
