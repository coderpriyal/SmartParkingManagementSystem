package com.example.service;

public class Validator {
    public static  boolean isValidVehicleNumber(String num)
    {
        return num.matches("^[A-Z]{2}\\d{2}[A-Z]{2}\\d{4}$");
    }
    public static boolean isValidMobileNumber(String num) {
        return num.matches("\\d{10}");
    }
}
