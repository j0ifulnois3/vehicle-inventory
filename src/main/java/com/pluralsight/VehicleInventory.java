package com.pluralsight;
import java.util.Scanner;

public class VehicleInventory {
    // Static scanner so all methods can see it
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // The Club Capacity (20 tables)
        Vehicle[] inventory = new Vehicle[20];
        int vehicleCount = 0;

        // Preload the first 6 "Hosts" into the ledger
        inventory[vehicleCount++] = new Vehicle(101121L, "Ford Explorer", "Red", 45000, 13500.00f);
        inventory[vehicleCount++] = new Vehicle(101122L, "Toyota Camry", "Blue", 60000, 11000.00f);
        inventory[vehicleCount++] = new Vehicle(101123L, "Chevrolet Malibu", "Black", 50000, 9700.00f);
        inventory[vehicleCount++] = new Vehicle(101124L, "Honda Civic", "White", 70000, 7500.00f);
        inventory[vehicleCount++] = new Vehicle(101125L, "Subaru Outback", "Green", 55000, 14500.00f);
        inventory[vehicleCount++] = new Vehicle(101126L, "Jeep Wrangler", "Yellow", 30000, 16000.00f);

        boolean clubIsOpen = true;

        while (clubIsOpen) {
            System.out.println("\n--- Joi's Car Journal Vehicle Inventory ---");
            System.out.println("1 - List all vehicles");
            System.out.println("2 - Search by make/model");
            System.out.println("6 - Quit");
            System.out.print("Enter your command: ");

            int command = scanner.nextInt();
            scanner.nextLine(); // Fixes the "Scanner Bug"

            if (command == 1) {
                listAllVehicles(inventory, vehicleCount);
            } else if (command == 6) {
                clubIsOpen = false;
                System.out.println("Thank you for using Joi's Vehicle Journal! Take Care!");
            } else {
                System.out.println("And I, Oop ! Try Again, boo.");
            }
        }
    }

    // Haruhi reads the Attendance List
    private static void listAllVehicles(Vehicle[] inventory, int count) {
        System.out.println("\n--- Current Inventory ---");
        for (int i = 0; i < count; i++) {
            Vehicle v = inventory[i];
            System.out.println("ID: " + v.getVehicleId() +
                    " | " + v.getMakeModel() +
                    " | Color: " + v.getColor() +
                    " | Price: $" + v.getPrice());
        }
    }
}