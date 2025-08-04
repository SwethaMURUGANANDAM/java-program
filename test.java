import java.util.Scanner;
public class test{
    public static void main(String[]args){
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        System.out.println("enter the input element");
        int[]array=new int[n];
        System.out.println("enter the array of element");
        for(int i=0;i<n;i++){
            array[i]=in.nextInt();
        }

        int value=2013;
        for(int i=0;i<n;i++){
            if(value==array[i]){
                System.out.println("true");
            }else if(value!=array[i]){
                System.out.println("false");
            }
        
            
        }
    }
}