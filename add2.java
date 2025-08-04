import java.util.Scanner;
public class add2{
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);
        System.out.print("enter the number of elements in the array");
        int n=scanner.nextInt();
        int[] array=new int[n];
        System.out.println("enter the elements of the array");
        for(int i=0;i<n;i++){
            array[i]=scanner.nextInt();
        }
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=array[i];
        }
        System.out.println("the sum of the elements in the array"+sum);
    }
}
