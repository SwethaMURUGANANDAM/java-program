import java.util.Scanner;
public class duplicate{
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        System.out.print("enter the no of element");
        int[]array=new int[n];
        System.out.println("enter the elements of array");
        for(int i=0;i<n;i++){
            array[i]=scanner.nextInt();
        }
        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<n;j++){
                if(array[i]==array[j]){
                    System.out.println("duplicate element is":+array[i]);
                }
            }
        }
    }
}
