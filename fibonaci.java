import java.util.Scanner;
public class fibonaci{
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.print("enter the number of term in the fibonaci sequence");
        int n=scanner.nextInt();
        if(n<=0){
            System.out.print("please enter a positive integer");
        }else{
            System.out.print("fibonaci sequence");
            int first=0;
            int second=1;
            for(int i=1;i<=n;i++){
                System.out.println(first + " ");
                int next=first+second;
                first=second;
                second=next;
            }
        }


    }
}


