import java.util.Scanner;
public class reverse1{
     public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
     System.out.println("enter the number of element");
     int a=in.nextInt();
     int b=in.nextInt();
     int c= in.nextInt();
     int start=0;
     int last=length-1;
     for(int i=0;i<=3;i++){
        if(start<last){
            int temp =start;
           int  start= last;
           int  last =temp;
           start++;
           last--;
        }
     }
    }
}