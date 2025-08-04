import java.util.Scanner;
public class element{
    public static void main(String[]args){
     Scanner a =new Scanner(System.in);
     System.out.println("enter the input number");
     int n=a.nextInt();
     int[]array=new int[n];
     System.out.println("enter the elements of the array");
     for(int i=0;i<n;i++){
        array[i]=a.nextInt();
     }
     int max= array[0];
     int min= array[0];
     for(int i=0;i<n;i++){
        if(max<array[i]){
            max= array[i];
        }
        if(min>array[i]){
            min= array[i];
        }
     }
     System.out.println("the minimum element of the array"+min+"the maximum element of the array"+max);


    }
}