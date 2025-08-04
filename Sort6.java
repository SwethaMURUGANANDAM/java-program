import java.util.Scanner;
public class Sort6{
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);
        System.out.print("enter the number of elements in the array");
        int n=scanner.nextInt();
        int[]array=new int[n];
        System.out.println("enter the elements of the array");
        for(int i=0;i<n;i++){
            array[i]=scanner.nextInt();
        }
        for(int i=0;i<n-1;i++){
        for(int j=0;j<n-1;j++){
            if(array[i]<array[j+1]){
                int temp =array[i];
                array[i]=array[j+1];
                array[j+1]=temp;
            }
        }
        }
        System.out.print("sorted array");
        for(int i=0;i<n;i++){
            System.out.print(array[i]+" ");
        }
    }
}
