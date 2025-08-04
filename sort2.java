import java.util.Scanner;
import java.util.Arrays;
public class sort2{
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);
        System.out.print("enter the number of elements in the array");
        int n=scanner.nextInt();
        int[]array=new int[n];
        System.out.println("enter the element of the array");
        for(int i=0;i<n;i++){
            array[i]=scanner.nextInt();
        }
        Arrays.sort(array);
        System.out.println("the sorted array in ascending order is");
        for(int num:array){
            System.out.print(num+" ");
        }

    }

}
 
