import java.util.Scanner;
public class main49{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("enter the input number");
        int n =in.nextInt();
        System.out.println("enter the array element");
        int[]array= new int[n];
        for(int i=0;i<n;i++){
            array[i]=in.nextInt();
        }
        System.out.println("the no  element search in the array");
        int x =in.nextInt();
        int index = -1;
        for(int i=0;i<n;i++){
            if(array[i]==x){
                index =i;
                break;
            }
        }
    System.out.println(index);
        }
    }

