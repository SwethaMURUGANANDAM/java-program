import java.util.Scanner;
public class main9{
    public static void main(String[]args){
        Scanner scanner =new Scanner(System.in);
        System.out.println("enter the no");
        int number=scanner.nextInt();
        int sum=0;
        for(int i=1;i<=number;i++){
            int a =number*i;
            sum+=a;
        }
        System.out.println(sum);

    }
}
