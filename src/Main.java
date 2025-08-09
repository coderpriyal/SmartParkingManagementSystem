import com.example.model.*;
import com.example.service.ParkingLotManager;
import com.example.user.*;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        ParkingLotManager manager = new ParkingLotManager(15); // total slots
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nWelcome to Smart Parking Management System");
            System.out.println("1. Regular User");
            System.out.println("2. Admin");
            System.out.println("3. Exit");
            System.out.print("Select Role: ");
            int role = scanner.nextInt();
            scanner.nextLine();

            if (role == 1) {
                RegularUser user = new RegularUser(manager);
                while (true) {
                    System.out.println("\n1. Park Vehicle");
                    System.out.println("2. Unpark Vehicle");
                    System.out.println("3. Go Back");
                    int choice = scanner.nextInt();
                    scanner.nextLine();

                    switch (choice) {
                        case 1:
                            System.out.print("Enter Owner Name: ");
                            String name = scanner.nextLine();

                            System.out.print("Enter Vehicle Number (XX00XX0000): ");
                            String number = scanner.nextLine().toUpperCase();

                            System.out.print("Enter Mobile Number (10 digits): ");
                            String mobile = scanner.nextLine();

                            System.out.println("Select Vehicle Type:");
                            System.out.println("1. Two-Wheeler");
                            System.out.println("2. Four-Wheeler");
                            System.out.println("3. Electric");
                            int type = scanner.nextInt();
                            scanner.nextLine();

                            Vehicle vehicle;
                            switch (type) {
                                case 1:
                                    vehicle = new TwoWheeler(name, number, mobile);
                                    break;
                                case 2:
                                    vehicle = new FourWheeler(name, number, mobile);
                                    break;
                                case 3:
                                    vehicle = new ElectricVehicle(name, number, mobile);
                                    break;
                                default:
                                    System.out.println("Invalid type.");
                                    continue;
                            }

                            user.parkVehicle(vehicle);
                            break;

                        case 2:
                            System.out.print("Enter Vehicle Number to unpark: ");
                            String exitNumber = scanner.nextLine().toUpperCase();
                            user.unparkVehicle(exitNumber);
                            break;

                        case 3:
                            System.out.println("Returning to main menu...");
                            break;
                        default:
                            System.out.println("Invalid option.");
                            continue;
                    }

                    if (choice == 3) break;
                }
            } else if (role == 2) {
                AdminUser admin = new AdminUser(manager);
                while (true) {
                    System.out.println("\n1. View Parked Vehicles");
                    System.out.println("2. Generate Report");
                    System.out.println("3. Go Back");
                    int choice = scanner.nextInt();
                    scanner.nextLine();

                    switch (choice) {
                        case 1:
                            admin.viewAllParkedVehicles();
                            break;
                        case 2:
                            admin.generateReport();
                            break;
                        case 3:
                            System.out.println("Returning to main menu...");
                            break;
                        default:
                            System.out.println("Invalid option.");
                    }

                    if (choice == 3) break;
                }
            } else if (role == 3) {
                System.out.println("Exiting... Goodbye!");
                break;
            } else {
                System.out.println("Invalid role selection.");
            }
        }

        scanner.close();
    }
}
