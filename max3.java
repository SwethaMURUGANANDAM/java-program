public class max3{
    public static void main(String[] args) {
         int[]array={20,10,20,4,100};
         int largest=array[0];
         for(int i=0;i<5;i++){
            if(largest<array[i]){
                largest=array[i];
            }
           
         }

      System.out.println("the largest element"+largest); 
         }
    }
