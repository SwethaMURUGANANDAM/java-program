import java.util.Arrays;
import java.util.Collections;
public class order2{
    public static void main(String[]args){
        Integer[]array={5,2,8,1,3};
        Arrays.sort(array,Collections.reverseOrder());
        System.out.println("Sorted array in descending order"+Arrays.toString(array));
    }
}
