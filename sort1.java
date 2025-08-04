import java.util.Scanner;
import java.util.Arrays;
public class sort1{
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);
        System.out.print("enter the no");
        int n=scanner.nextInt();
        int[]array=new int[n];
        System.out.print("enter the element of the array");
        for( int i=0;i<n;i++){
            array[i]=scanner.nextInt();
            Arrays.sort(array);
            System.out.println(Arrays.toString(array));

        }
    }
}
