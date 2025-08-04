import java.util.Scanner;
public class largest2{
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        System.out.println("enter the no of elements in the array");
        int n= in.nextInt();
        int[]array= new int[n];
        System.out.println("enter the element of the array");
        for(int i=0;i<n;i++){
            array[i]= in.nextInt();
        }
        int max=0;
        for(int i=0;i<n;i++){
            if(max<array[i]){
                max= array[i];
            
            }
        }

                System.out.println("the largest element"+max);
    }
}
