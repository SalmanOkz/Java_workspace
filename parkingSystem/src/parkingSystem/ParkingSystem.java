package parkingSystem;

import java.util.Scanner;

public class ParkingSystem {
    static int maxCapacityPerSlot = 10;
    static int carSlot1 = maxCapacityPerSlot;
    static int scooterSlot1 = maxCapacityPerSlot;
    static int carSlot2 = maxCapacityPerSlot;
    static int scooterSlot2 = maxCapacityPerSlot;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            displayGarageStatus();

            System.out.println("Enter the type of vehicle (car or scooter) or 'exit' to quit: ");
            String vehicleType = scanner.nextLine().toLowerCase();

            if (vehicleType.equals("exit")) {
                System.out.println("Exiting the program.");
                break;
            }

            if (vehicleType.equals("car")) {
            	
            	System.out.println("Enter Registration Number of Your car: ");
            	long Registration = scanner.nextLong();
            	
                parkCar();
                
                	
                
            } else if (vehicleType.equals("scooter")) {
            	System.out.println("Enter Registration Number of Your scooter: ");
            	long Registration = scanner.nextLong();
                parkScooter();
            } else {
                System.out.println("Invalid vehicle type. Please enter 'car' or 'scooter'.");
            }
        }

        scanner.close();
    }

    static void displayGarageStatus() {
        System.out.println("Garage Status:");
        System.out.println("Slot 1 - Car: " + carSlot1 + "/" + maxCapacityPerSlot);
        System.out.println("Slot 1 - Scooter: " + scooterSlot1 + "/" + maxCapacityPerSlot);
        System.out.println("Slot 2 - Car: " + carSlot2 + "/" + maxCapacityPerSlot);
        System.out.println("Slot 2 - Scooter: " + scooterSlot2 + "/" + maxCapacityPerSlot);
    }

    static void parkCar() {
        if (carSlot1 > 0) {
            carSlot1--;
            System.out.println("Car parked in slot 1, slot 1 remaining: " + carSlot1);
        } else if (carSlot2 > 0) {
            carSlot2--;
            System.out.println("Car parked in slot 2, slot 2 remaining: " + carSlot2);
        } else {
            System.out.println("No available car slots.");
        }
    }

    static void parkScooter() {
        if (scooterSlot1 > 0) {
            scooterSlot1--;
            System.out.println("Scooter parked in slot 1, slot 1 remaining: " + scooterSlot1);
        } else if (scooterSlot2 > 0) {
            scooterSlot2--;
            System.out.println("Scooter parked in slot 2, slot 2 remaining: " + scooterSlot2);
        } else {
            System.out.println("No available scooter slots.");
        }
    }
}
