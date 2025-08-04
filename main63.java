import java.util.Scanner;
public class  main63{
    
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        System.out.println("enter the input number");
        int n=in.nextInt();
        System.out.println("enter the array element");
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=in.nextInt();
        }
        int min =arr[0];
        int max=arr[0];
        for(int i=1;i<n;i++){
            if(arr[i]<min){
                min=arr[i];
            }
            if(max<arr[i]){
               max=arr[i];
            }
            
        }
        System.out.println("the maximum element"+max);
        System.out.println("the minimum element"+min);
    }
}