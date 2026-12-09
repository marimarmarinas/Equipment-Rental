

import java.util.Scanner;

public class RentalApp {

    static Scanner input = new Scanner(System.in);

    static Equipment[] cameras = {
        new DSLR("C01", "Canon EOS 90D", 500.00, "Available"),
        new DSLR("C02", "Nikon D7500", 450.00, "Available"),
        new DSLR("C03", "Canon EOS 1500D", 350.00, "Available"),
        new Mirrorless("C04", "Sony A6400", 600.00, "Available"),
        new Mirrorless("C05", "Fujifilm X-T30", 550.00, "Available")
    };

    public static void main(String[] args) {

        int choice = 0;

        while (choice != 3) {

            System.out.println("\n========================================");
            System.out.println("       CAMERA RENTAL SYSTEM");
            System.out.println("========================================");
            System.out.println("1. View Equipment");
            System.out.println("2. Rent Equipment");
            System.out.println("3. Exit");
            System.out.println("========================================");
            System.out.print("Enter choice: ");

            if (input.hasNextInt()) {

                choice = input.nextInt();
                input.nextLine();

                if (choice == 1) {
                    viewEquipment();
                }
                else if (choice == 2) {
                    rentEquipment();
                }
                else if (choice == 3) {
                    System.out.println("Thank you for using Camera Rental System!");
                }
                else {
                    System.out.println("Error: Invalid menu choice.");
                }

            } else {

                System.out.println("Error: Please enter a valid number.");
                input.nextLine();
            }
        }

        input.close();
    }

    public static void viewEquipment() {

        System.out.println("\n========================================");
        System.out.println("              CAMERA LIST");
        System.out.println("========================================");
        System.out.println("ID      NAME                  DAILY RATE    STATUS");
        System.out.println("---------------------------------------------------");

        for (int i = 0; i < cameras.length; i++) {

            System.out.println(String.format("%-8s%-22s%-14.2f%s",
                cameras[i].getId(),
                cameras[i].getName(),
                cameras[i].getDailyRate(),
                cameras[i].getStatus()
            ));
        }

        System.out.println("---------------------------------------------------");
    }

    public static void rentEquipment() {

        System.out.println("\n========================================");
        System.out.println("             RENT EQUIPMENT");
        System.out.println("========================================");

        while (true) {

            System.out.print("Enter Equipment ID: ");
            String id = input.nextLine();

            Equipment selected = null;

            for (int i = 0; i < cameras.length; i++) {

                if (cameras[i].getId().equalsIgnoreCase(id)) {
                    selected = cameras[i];
                    break;
                }
            }

            if (selected == null) {
                System.out.println("Error: Equipment ID not found.");
                continue;
            }

            if (selected.getStatus().equals("Rented")) {
                System.out.println("Error: This equipment is already rented.");
                continue;
            }

            System.out.print("Enter number of days: ");

            if (input.hasNextInt()) {

                int days = input.nextInt();
                input.nextLine();

                if (days < 1) {
                    System.out.println("Error: Number of days must be at least 1.");
                    continue;
                }

                double rentalFee = selected.getDailyRate() * days;
                double totalFee = selected.calculateFee(days);
                double additionalCharge = totalFee - rentalFee;

                Rentable rentable = selected;
                rentable.rent(days);

                System.out.println("\n========================================");
                System.out.println("           RENTAL SUMMARY");
                System.out.println("========================================");
                System.out.println("Equipment ID: " + selected.getId());
                System.out.println("Equipment Name: " + selected.getName());
                System.out.println("Number of Days: " + days);
                System.out.println("Daily Rate: PHP " + String.format("%.2f", selected.getDailyRate()));
                System.out.println("Rental Fee: PHP " + String.format("%.2f", rentalFee));
                System.out.println("Additional Charge: PHP " + String.format("%.2f", additionalCharge));
                System.out.println("Total Fee: PHP " + String.format("%.2f", totalFee));
                System.out.println("Status: " + selected.getStatus());
                System.out.println("========================================");

                break;

            } else {

                System.out.println("Error: Please enter a valid number.");
                input.nextLine();
            }
        }
    }
}
