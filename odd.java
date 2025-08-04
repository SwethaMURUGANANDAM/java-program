import java.util.Scanner;
public class odd{
    public static void main(String[] args) {
        
    
    Scanner a= new Scanner(System.in);
    System.out.print("enter the input number");
    int input =a.nextInt();
    if(input%2==0){
        System.out.println("the no is even");
    }else{
        System.out.println("the no is odd");
    }
}
}


