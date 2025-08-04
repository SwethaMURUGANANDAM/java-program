import java.util.Scanner;
public class evennumber{
    public static void main(String[] args) {
        Scanner a =new Scanner(System.in);
        System.out.println("enter the number of even numbers to sum:");
        int n =a.nextInt();
        int sum =0;
        for(int i=1;i<=n;i++){
            int evennumber =2*i;
            sum+= evennumber;
        }
        System.out.println("the sum of the first"+n+" even number is :"+sum);
        
        
         
    }
}
