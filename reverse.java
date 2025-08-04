import java.util.Scanner;
public class reverse{
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);
        System.out.print("enter the n value");
        int n= scanner.nextInt();
        int[]array=new int[n];
        System.out.println("enter"+n+"elements of array");
        for(int i=0;i<n;i++){
            array[i]=scanner.nextInt();
        }
        reverseArrays(array);
                System.out.println(
                    "reversed array");
                for(int num: array){
                    System.out.println(num + " ");
                }
            }
        
            private static void reverseArrays(int[] array) {
                    int start=0;
                    int end=array.length-1;
                    while(start<end){
                        int temp=array[start];
                        array[start]=array[end];
                        array[end]=temp;
                        start++;
                        end--;
                    }    
        
            }
}
