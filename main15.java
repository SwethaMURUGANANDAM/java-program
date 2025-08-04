import java.util.Scanner;
public class main15{
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.print("enter the number");
        int n= scanner.nextInt();
        for(int i=1;i<=n;i++){
            if(n%i==0){
                System.out.println(i+" ");
        
            }
        }
    }
}
    

