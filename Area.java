import java.util.Scanner;

class Area {
    public static void main(String args[]) {
        Scanner Myobj = new Scanner(System.in);
        System.out.println("Enter the length and breadth of the rectangle:");
        System.out.println("Enter length:");
        double length = Myobj.nextDouble();
        System.out.println("Enter the breadth of the rectangle:");
        double breadth = Myobj.nextDouble();
        double area = length * breadth;
        double perimeter = 2 * (length + breadth);
        System.out.println("Area of rectangle:" + area);
        System.out.println("The perimeter of the rectangle is: " + perimeter);
        Myobj.close();
    }
}