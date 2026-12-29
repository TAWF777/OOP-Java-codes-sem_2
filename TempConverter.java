import java.util.Scanner;

public class TempConverter {
    public static void main(String[] args) {
        Scanner Myobj = new Scanner(System.in);
        System.out.println("Enter temperature in celsius :");
        double celsius = Myobj.nextDouble();
        double Farenheit = (celsius * 9 / 5) + 32;
        System.out.println("Temperature in farenheit :" + Farenheit);
        Myobj.close();
    }
}