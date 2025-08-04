import java.util.Scanner;
public class count{
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);
        System.out.print("enter a number to count its digits");
        int number=scanner.nextInt();
        if(number<0){
            number-= number;
        }
        int digitCount=0;
        if(number==0){
            digitCount+=1;
        }else{
            while(0<number){
                digitCount++;
                number/=10;
            }
        }
        System.out.println("the number of digit is the given number"+digitCount);
    }

}