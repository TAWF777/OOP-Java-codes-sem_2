import java.util.Scanner;

public class StudentReport {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner sc = new Scanner(System.in);

        // Accept student details
        System.out.print("Enter roll number: ");
        String roll = sc.nextLine();

        System.out.print("Enter full name: ");
        String name = sc.nextLine();

        // Accept marks in three subjects
        System.out.print("Enter Mathematics marks: ");
        int math = sc.nextInt();

        System.out.print("Enter Physics marks: ");
        int physics = sc.nextInt();

        System.out.print("Enter Computer marks: ");
        int computer = sc.nextInt();

        // Validate marks
        if (math < 0 || math > 100 ||
            physics < 0 || physics > 100 ||
            computer < 0 || computer > 100) {

            System.out.println("Error: Invalid marks.");

        } else {

            // Calculate total and percentage
            int total = math + physics + computer;
            double percentage = (total / 300.0) * 100;

            // Check pass or fail status
            String status;

            if (math >= 40 && physics >= 40 &&
                computer >= 40) {
                status = "PASS";
            } else {
                status = "FAIL";
            }

            // Display student report card
            System.out.println("\n----- STUDENT REPORT CARD -----");
            System.out.println("Roll Number: " + roll);
            System.out.println("Student Name: " + name);
            System.out.println("Mathematics: " + math);
            System.out.println("Physics: " + physics);
            System.out.println("Computer: " + computer);
            System.out.println("Total Marks: " + total + "/300");
            System.out.printf("Percentage: %.2f%%%n", percentage);
            System.out.println("Result: " + status);
        }

        sc.close();
    }
}