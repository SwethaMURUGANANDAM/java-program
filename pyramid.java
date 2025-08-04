import java.util.Scanner;

public class pyramid {
    public static void main(String[] args) {
        // Scanner to take input from the user
        Scanner scanner = new Scanner(System.in);

        // Input number of rows
        System.out.print("Enter number of rows: ");
        int n = scanner.nextInt();

        // Generate the pyramid pattern
        for (int i = 1; i <= n; i++) {
            // Print spaces for alignment
            for (int j = i; j < n; j++) {
                System.out.print(" ");
            }

            // Print the number in the row
            for (int j = 1; j <= i; j++) {
                System.out.print(i + " ");
            }

            // Move to the next line after each row
            System.out.println();
        }

        // Close the scanner to avoid resource leak
        scanner.close();
    }
}




        


    


