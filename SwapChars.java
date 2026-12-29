import java.util.Scanner;

public class SwapChars {
    public static void main(String[] args) {
        Scanner Myobj = new Scanner(System.in);

        System.out.println("Enter 1st character:");
        String str1 = Myobj.next();

        System.out.println("Enter the 2nd character:");
        String str2 = Myobj.next();

        // Swap using a temporary variable
        String temp = str1;
        str1 = str2;
        str2 = temp;

        System.out.println("The 1st and 2nd characters are: " + str1 + " and " + str2);
        Myobj.close();
    }
}
