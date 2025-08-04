import java.util.Scanner;
public class main14{
    public static void main(String[]args){
        Scanner input=new Scanner(System.in);
        char gen;
        System.out.println("enter the gender (m/f)");
        gen=input.next().charAt(0);
        switch(gen){
            case 'M':
            case 'm':
            System.out.println("Male");
            break;
            case 'F':
            case 'f':
            System.out.println("female");
            break;
            default:
            System.out.println("unspecified gender");
            break;
        }
    }
}
