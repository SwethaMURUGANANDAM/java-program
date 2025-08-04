import java.util.Scanner;
public class max2{
    public static void main(String[] args){
        Scanner a = new Scanner(System.in);
        System.out.println("enter even number");
        int n1 =a.nextInt();
        int n2 =a.nextInt();
        if(n1==n2){
            System.out.println("both no is equal:: n1="+n1+" and n2 ="+n2+"");

        }else if(n1<n2)
        {
            System.out.println("number n2 is max::"+n2);
        }else{
            System.out.println("number n1 is max::"+n1);
        }

        }
    }


