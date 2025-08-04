import java.util.Scanner;
public class duplicate3{
    public static void main(String[]args){
        Scanner in=new Scanner(System.in);
        System.out.println("enter the number of element");
        int n=in.nextInt();
        System.out.println("enter the array value");
        int[]array=new int[n];
        for(int i=0;i<n;i++){
            array[i]=in.nextInt();
        }
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(array[i]==array[j]&&array[i]!=array[j]){
                    System.out.println("enter the duplicate element"+array[i]);
                }
            }
        }
    }
}