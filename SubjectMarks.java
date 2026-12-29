import java.util.Scanner;
public class SubjectMarks {
    public static void main(String[] args) {
        Scanner Myobj = new Scanner(System.in);
        for (int i=1; i<6; i++) {
            System.out.println("THE MARKS OF STUDENT" + i + ":");
            int total = 0;
            
            for (int j=1; j<7; j++) {
                System.out.println("The Marks of Subject" + j + ":");
                int marks = Myobj.nextInt();
                total = total + marks;
            }
            double percentage = total/6.0;
            System.out.println("The total marks are:" + total + "/600");
            System.out.printf("Percentage is: %.2f%%\n", percentage);
        }
        Myobj.close();
    }
}