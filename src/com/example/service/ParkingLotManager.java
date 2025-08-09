package com.example.service;

import com.example.exception.*;
import com.example.model.*;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class ParkingLotManager {
    private Map<String, ParkingDetails> parkedVehicles = new HashMap<>();
    private Queue<ParkingSlot> availableSlots = new LinkedList<>();
    private Set<String> activeVehicleNumbers = new HashSet<>();
    private List<ParkingDetails> history = new ArrayList<>();

    public ParkingLotManager(int totalSlots) {
        for (int i = 1; i <= totalSlots; i++) {
            availableSlots.add(new ParkingSlot("P" + i));
        }
    }

    public void parkVehicle(Vehicle vehicle) throws Exception {
        if (!Validator.isValidVehicleNumber(vehicle.getVehicleNumber()))
            throw new InvalidVehicleNumberException();
        if (!Validator.isValidMobileNumber(vehicle.getMobileNumber()))
            throw new InvalidMobileNumberException();
        if (activeVehicleNumbers.contains(vehicle.getVehicleNumber()))
            throw new Exception("Vehicle already parked.");
        if (availableSlots.isEmpty())
            throw new ParkingLotFullException();

        ParkingSlot slot = availableSlots.poll();
        ParkingDetails details = new ParkingDetails(vehicle, slot.getSlotId());

        activeVehicleNumbers.add(vehicle.getVehicleNumber());
        parkedVehicles.put(vehicle.getVehicleNumber(), details);

        System.out.printf("Vehicle added: %s | Slot: %s | Entry Time: %s\n",
                vehicle.getVehicleNumber(),
                slot.getSlotId(),
                vehicle.getEntryTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
    }
    public void unparkVehicle(String vehicleNumber) throws Exception {
        if (!parkedVehicles.containsKey(vehicleNumber))
            throw new VehicleNotFoundException();

        ParkingDetails details = parkedVehicles.get(vehicleNumber);
        LocalDateTime exitTime = LocalDateTime.now();
        Duration duration = Duration.between(details.getVehicle().getEntryTime(), exitTime);
        double fee = details.getVehicle().calculateFee(duration);

        details.setExitTime(exitTime);
        details.setFee(fee);
        history.add(details);

        availableSlots.add(new ParkingSlot(details.getSlotId()));
        parkedVehicles.remove(vehicleNumber);
        activeVehicleNumbers.remove(vehicleNumber);

        System.out.printf("Vehicle exited: %s | Duration: %d hr %d min | Fee: ₹%.2f\n",
                vehicleNumber, duration.toHours(), duration.toMinutesPart(), fee);
    }
    public void viewAllParkedVehicles() {
        System.out.println("Vehicles currently parked:");
        for (ParkingDetails d : parkedVehicles.values()) {
            System.out.printf("%s (%s) - Since: %s\n",
                    d.getVehicle().getVehicleNumber(),
                    d.getVehicle().getVehicleType(),
                    d.getVehicle().getEntryTime().format(DateTimeFormatter.ofPattern("hh:mm a")));
        }
    }
    public void generateReport() {
        System.out.println("[Admin Report]");
        System.out.println("- Total Vehicles Parked: " + parkedVehicles.size());

        Map<String, Long> countByType = parkedVehicles.values().stream()
                .collect(Collectors.groupingBy(p -> p.getVehicle().getVehicleType(), Collectors.counting()));
        countByType.forEach((type, count) ->
                System.out.println("- " + type + " Vehicles: " + count));

        long twoWheelersOver3Hours = parkedVehicles.values().stream()
                .filter(p -> p.getVehicle() instanceof TwoWheeler)
                .filter(p -> Duration.between(p.getVehicle().getEntryTime(), LocalDateTime.now()).toHours() > 3)
                .count();

        System.out.println("- 2-Wheelers > 3 hours: " + twoWheelersOver3Hours);
    }

    public List<ParkingDetails> getHistory() {
        return history;
    }

}
