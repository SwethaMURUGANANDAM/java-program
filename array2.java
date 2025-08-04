import java.util.Scanner;
 public class array2{
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);
        System.out.println("enter the no of elements in the array");
        int n=scanner.nextInt();
        int[]array=new int[n];
        System.out.println("enter the elements of the array");
        for(int i=0;i<n;i++){
            array[i]=scanner.nextInt();
        }
        int max=array[0];
        for(int i=0;i<n;i++){
            if(max<array[i]){
                max=array[i];
            }
        }
        System.out.print("the maximum number element of the arry"+max);
    }
}