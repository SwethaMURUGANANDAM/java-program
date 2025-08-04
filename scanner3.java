import java.util.Scanner;
import java.util.Arrays;
public class scanner3{
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        System.out.println("enter the array element");
        int[] array=new int[n];
        int n=in.nextInt();
                System.out.println("enter the array element");
        for(int i=0;i<n;i++){
            array[i]=in.nextInt();

        }
        System.out.println("enter the element to remove");
        int valueToRemove =in.nextInt();
        int num;
        array=Arrays.stream(array).filter( num-num!=valueToRemove).toArray();
        System.out.println("updated array"+Arrays.toString(array));
    }
}
