public class overriding {
    static int m(int x,int y){
        return x+y;

    }
    static double m(double x,double y){
        return x+y;
    }
    public static void main(String[] args) {
        int myNum1=m(8,5);
        double myNum2=m(4.3,6.28);
        System.out.println("int"+myNum1);
        System.out.println("double"+myNum2);




    }
    
}
