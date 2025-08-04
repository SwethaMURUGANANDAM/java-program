import java.util.Arrays;
public class duplicate2{
    public static void main(String[]args){
        int[] inputArray={1,2,2,3,4,4,5};
        Arrays.sort(inputArray);
        int[]tempArray=new int[inputArray.length];
        int j=0;
        for(int i=0;i<inputArray.length-1;i++){
            if(inputArray[i]!=inputArray[i+1]){
                tempArray[j++]=inputArray[i];
            }
        } 
        tempArray[j++]=inputArray[inputArray.length-1];
        int[]UniqueArray=Arrays.copyOf(tempArray,j);
        System.out.println("array with duplicate removed"+Arrays.toString(UniqueArray));
    }
}
