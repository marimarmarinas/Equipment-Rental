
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

        int choice;

        do {
            System.out.println("\n===== CAMERA RENTAL SYSTEM =====");
            System.out.println("[1] View Cameras");
            System.out.println("[2] Rent Camera");
            System.out.println("[0] Exit");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("View Cameras feature will be added.");
                    break;

                case 2:
                    System.out.println("Rent Camera feature will be added.");
                    break;

                case 0:
                    System.out.println("Thank you for using our system!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }
}
