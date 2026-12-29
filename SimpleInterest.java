import java.util.Scanner;
public class SimpleInterest {
    public static void main(String[] args) {
        Scanner Myobj = new Scanner(System.in);
        System.out.println("Enter the principal amount:");
        double principal = Myobj.nextDouble();
        System.out.println("Enter rate of interest:");
        double rate = Myobj.nextDouble();
        System.out.println("Enter the time in years:");
        double time = Myobj.nextDouble();
        double SimpleInterest = (principal * rate * time)/100;
        System.out.println("The Simple Interest is:" +  SimpleInterest);
        System.out.println("The total amount to be paid is:" + (principal + SimpleInterest));
        Myobj.close();

    }

}