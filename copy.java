import java.util.Scanner;
public class copy{
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.print("enter the no of element");
        int n=in.nextInt();
        System.out.print("enter the array of the element");
        int[] a={3,5,7,8};
        int[] b={7,8,9,3};
        a=b;
        System.out.println(a.length);
        System.out.println(b.length);

        for(int i=0;i<a.length;i++){
            System.out.println(a[i]+ " ");
        }
        for(int j=0;j<b.length;j++){
            System.out.println(b[j]+ " ");
        }
    }
}