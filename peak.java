
public class peak{

    public static boolean hasPeakElement(int[] arr) {
        for (int i = 1; i < arr.length - 1; i++)
            if (arr[i] > arr[i +1] ) {

            
            return true;
        
         else{
    return false;
}
            }
        }
    

    public static void main(String[] args) {
        int[] arr = {1,2,4,5,7,8,3};
        System.out.println(hasPeakElement(arr)); // Output: true
    }
}