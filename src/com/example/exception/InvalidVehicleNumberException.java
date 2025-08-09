package com.example.exception;

public class InvalidVehicleNumberException extends Exception {

    public InvalidVehicleNumberException() {

        super("Invalid vehicle number format. Excepted: XX00XX0000 ");
    }
}
