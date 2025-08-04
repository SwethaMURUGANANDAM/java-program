import java.util.Scanner;
public class average2{
    public static void main(String[]args){
        Scanner in=new Scanner(System.in);
        System.out.println("enter the number");
        int n=in.nextInt();
        int sum=0;
        for(int i=1;i<=n;i++){
            System.out.println(i);
            sum+=i;
        }
        System.out.println(sum);
        System.out.println(sum/n);
    }
}