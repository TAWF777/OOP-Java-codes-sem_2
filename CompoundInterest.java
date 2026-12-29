import java.util.Scanner;

public class CompoundInterest {
    public static void main(String[] args) {
        Scanner Myobj = new Scanner(System.in);
        System.out.println("Enter the principaal amount:");
        double principal = Myobj.nextDouble();
        System.out.println("Enter rate of interest per year:");
        double rate = Myobj.nextDouble() / 100;
        System.out.println("Number of times iinterest compounds:");
        double number = Myobj.nextDouble();
        System.out.println("Enter the time in years:");
        double time = Myobj.nextDouble();
        double FinalAmount = principal * Math.pow(1 + (rate / number), (number * time));
        System.out.println("THe final amount is: %.2f/n" + FinalAmount);
        double CompoundInterest = FinalAmount - principal;
        System.out.println("The Compound Interest is: %.2f/n" + CompoundInterest);
        Myobj.close();

    }
}