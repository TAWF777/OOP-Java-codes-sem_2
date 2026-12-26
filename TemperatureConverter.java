import java.utl.Scanner;
class TemperatureConverter{
    public static void main(String args[]);
    {
        Scanner MyObj=new Scanner(system.in);
        System.out.println("Temperature converter:");
        System.out.println("Enter the temperature in celsius:");
        double celsius=MyObj.nextDouble();
        double farenheit=(celsius*9/5)+32;
        System.out.println("The temperature in Farenheit is:"+farenheit);
        System.out.println("Enter the temperature in farenheit:");
        double farenheit1=MyObj.nextDouble();
        double celsius1=(farenheit-32)*5/9;
        System.out.println("The temperaature in celsius is:"+celsius1);
        MyObj.close(); 



    }
}
