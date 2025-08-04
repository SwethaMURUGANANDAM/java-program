
    
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class duplicate4 {
    public static void main (String []args){
        int[]array ={1,2,2,3,4,4,5,6,6,7};
        System.out.println("original array "+Arrays.toString(array));
        LinkedHashSet<Integer>set=new LinkedHashSet<>();
        for(int num:array){
            set.add(num);
        }
        @SuppressWarnings("rawtypes")
        int[]uniqueArray=set.stream().mapToInt(Integer::intValue).toArray();
        System.out.println("Array with duplicate removed:"+Arrays.toString(uniqueArray));
    }
}

