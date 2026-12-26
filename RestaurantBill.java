import java.util.Scanner;

public class RestaurantBill {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner sc = new Scanner(System.in);

        // Accept student details
        System.out.print("Enter your name: ");
        String studentName = sc.nextLine();

        System.out.print("Enter your roll number: ");
        String rollNumber = sc.nextLine();

        System.out.print("Enter your class section: ");
        String section = sc.nextLine();

        // Accept restaurant name
        System.out.print("Enter restaurant name: ");
        String name = sc.nextLine();

        // Accept total bill amount
        System.out.print("Enter total bill amount: ");
        double bill = sc.nextDouble();

        // Accept tip percentage
        System.out.print("Enter tip percentage: ");
        double tipPercent = sc.nextDouble();

        // Accept number of people
        System.out.print("Enter number of people: ");
        int people = sc.nextInt();

        // Validate input
        if (bill <= 0 || tipPercent < 0 || people <= 0) {
            System.out.println("Error: Invalid input.");
        } else {

            // Calculate tip and total amount
            double tip = bill * tipPercent / 100;
            double total = bill + tip;

            // Calculate amount per person
            double share = total / people;

            // Display the receipt
            System.out.println("\n----- RESTAURANT RECEIPT -----");
            System.out.println("Restaurant: " + name);
            System.out.printf("Bill amount: Rs. %.2f%n", bill);
            System.out.printf("Tip amount: Rs. %.2f%n", tip);
            System.out.printf("Total amount: Rs. %.2f%n", total);
            System.out.println("Number of people: " + people);
            System.out.printf("Amount per person: Rs. %.2f%n", share);
        }

        sc.close();
    }
}