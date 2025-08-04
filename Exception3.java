public class Exception3 {
    public static void main(String[] args) {
        try{
            int result=10/2;
            System.out.println("Result"+result);
        }
        catch(ArithmeticException e) {
            System.out.println("zero cannot be divided");
        }
        finally{
            System.out.println("finally always run on exception");
        }
    }
    
}
