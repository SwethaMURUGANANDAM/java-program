import java.util.Scanner;
public class second{
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("enter the number of value");
        int n= scanner.nextInt();
        int[]array=new int[n];
        System.out.println("enter the array value");
        for(int i=0;i<n;i++){
            array[i]=scanner.nextInt();
        }
       int  max=array[1];
       for(int i=0;i<n;i++){
        if(max<array[i]){
            max=array[i];
            
        }
       }
       System.out.println("second largest element is"+max);
        
    }
}
