import java.util.Scanner;
public class call{
    public static int factorial(int n){
        if(n==0||n==1){
            return 1;

        }else{
            return n*factorial(n-1);
        }
        public static void main(String[]args){
            Scanner scanner=new Scanner(System.in);
            System.out.println("enter a number to calculate its factorial");
            int number=scanner.nextInt();
            if(number<0){
                System.out.println("factorial is not defined for negative number");
            }else{
                int result=factorial(number);
                System.out.println("the factorial of"+number+"is"+result);
            }
        }
    }
}