package com.pluralsight;
import java.util.Scanner;

public class VehicleInventory {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        //
        Vehicle[] inventory = new Vehicle[20];
        // The Current Occupancy (How many hosts are actually at tables)
        int vehicleCount = 0;

        //
        inventory[vehicleCount] = new Vehicle(101121, "Ford Explorer", "Red", 45000, 13500.00f);
        vehicleCount++; // Move to the next empty table

        //

        boolean clubIsOpen = true;

        while (clubIsOpen) {
            System.out.println("\n--- Music Room #3 Inventory ---");
            System.out.println("1 - List all vehicles");
            System.out.println("2 - Search by make/model");
            System.out.println("6 - Quit");
            System.out.print("Enter your command: ");

            int command = scanner.nextInt();
            scanner.nextLine(); // THE SCANNER BUG FIX: Always clear the line after nextInt()!

            if (command == 1) {
                listAllVehicles(inventory, vehicleCount);
            } else if (command == 6) {
                clubIsOpen = false;
                System.out.println("The club is closing. See you next time, Princess!");
            } else {
                System.out.println("Kyouya says that's an invalid command.");
            }
        }
    }

    //
    private static void listAllVehicles(Vehicle[] inventory, int count) {
        for (int i = 0; i < count; i++) {
            Vehicle v = inventory[i];
            System.out.println("ID: " + v.getVehicleId() + " | " + v.getMakeModel() + " | Color: " + v.getColor());
        }
    }
}













