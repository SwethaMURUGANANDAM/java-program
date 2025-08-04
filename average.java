import java.util.Scanner;
public class average{
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        System.out.println("enter the number of element");
        int[]array=new int[n];
        System.out.println("enter the array of element");
        for(int i=0;i<n;i++){
            array[i]=in.nextInt();
        }
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=array[i];
        }
        System.out.println(sum);
        System.out.println(sum/n);
    }
}
