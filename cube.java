import java.util.Scanner;
public class cube{
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        System.out.println("enter the number");
        int n=in.nextInt();
        for(int i=1;i<=n;i++){
            System.out.println("number is"+i+"and"+"cube of "+i+"is"+(i*i*i));
        }
    }
}