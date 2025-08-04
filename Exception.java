public class Exception {
    public static void main(String[]args){
 try{
    int result=10/0;
    System.out.println("result"+result);
 }
 catch(ArithmeticException a){
    System.out.println("zero cannot be divided");
 }

    }
    
}
