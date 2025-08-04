public class main22 {
    public static void main(String[] args) {
        multiply myobj=new multiply();
        System.out.println(myobj.product(5,2));
        System.out.println(myobj.sum(5,10));
    }
}
class multiply{
    public static int product(int a,int b){
        return a*b;
    }
    public static int sum(int a,int b){
        return a+b;
    }
}
    

