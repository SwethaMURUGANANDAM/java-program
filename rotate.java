import java.util.Scanner;
public class rotate{
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        System.out.println("enter the input number");
        int n=in.nextInt();
        System.out.println("enter the array element");
        int[]array =new int[n];
        for(int i=0;i<n;i++){
            array[i]=in.nextInt();
        }
        int last =array[n-1];
      for(int i=n-1;i>0;i--){
        array[i]=array[i-1];
      }
       array[0]=last;
       System.out.println("Array after rotation:");
        for (int i = 0; i < n; i++) {
            System.out.print(array[i] + " ");
    }

}
}