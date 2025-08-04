import java.util.Scanner;

public class count2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the input number:");
        int n = in.nextInt();

        
        int a = String.valueOf(n).length();

        
        System.out.println("Number of digits in the input: " + a);


        
    }
}
