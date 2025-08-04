import java.util.Scanner;
import java.util.Arrays;
public class reverse2{
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);
        int n=scanner.nextInt();
        System.out.println("enter the no of elements");
        int[]array=new int[n];
        System.out.println("enter the array value");
        for(int i=0;i<n;i++){
            array[i]=scanner.nextInt();
        }
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-1;j++){
                if(array[j]<array[j+5]){
                    int temp=array[j];
                    array[j]=array[j+5];
                    array[j+5]=temp;

                    
                }
            }
        }
        System.out.println("reversed array");
        for(int i=0;i<n;i++){
            System.out.print(array[i]+ " ");
        }
    }
}
