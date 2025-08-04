public class Exception2 {
    public static void main(String[] args) {
        try{
            int[]num={1,2,3};
            System.out.println(num[2]);
        }
        catch(ArrayIndexOutOfBoundsException a){
            System.out.println("there is out of elements to call the array");

        }
    }
    
}
