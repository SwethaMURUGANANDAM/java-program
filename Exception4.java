public class Exception4 {
    public static void main(String[] args) {
        checkAge(10);
    }
    static void checkAge(int age){
        if(age<18){
            throw new ArithmeticException("not eligible to vote");
        }else{
            System.out.println("eligible to vote");
        }
    }
}

    

