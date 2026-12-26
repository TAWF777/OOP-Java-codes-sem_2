import java.util.Scanner;
class AreaParameter{
    public static void main(String args[])
    {
        Scanner MyObj=new Scanner(System.in);
        System.out.println("Enter length and breadth:");
        System.out.println("Enter the lenght:");
        double length=MyObj.nextDouble();
        System.out.println("Enter the breadth:");
        double breadth=MyObj.nextDouble();
        double area=length*breadth;
        double perimeter=2*(length+breadth);
        System.out.println("Area of rectangle:"+area);
        System.out.println("Perimeter of rectangle:"+perimeter);
        System.out.println("Enter the length, breadth and height of triangle:");
        System.out.println("Enter length of trianlge:");
        double length1=MyObj.nextDouble();
        System.out.println("Enter breadth of triangle:");
        double breadth1=MyObj.nextDouble();
        System.out.println("Enter height of triangle:");
        double height=MyObj.nextDouble();
        double area1=(1.0/2)*length1*breadth1;
        double volume=(1.0/2)*length1*breadth1*height;
        System.out.println("The area of triangle is:"+area1);
        System.out.println("Volume of triangle is:"+volume);
        MyObj.close();


    }
}