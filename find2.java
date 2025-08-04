public class find2{
    public static void main(String[] args) {
        int a[]={7,8,9,1,2};
        int t=9;
        int[] result=remove(a,t);
        System.out.println("array after removal");
        for(int num:result){
            System.out.println(num +" ");
        }
    }
    private static int[]remove(int[]a,int t){
        int count=0;
        for(int num:a){
            if(num!=t){
                count++;
            }
        }
        int[]result=new int[count];
        int index=0;
        for(int num:a){
            if(num!=t){
                result[index++]=num;
            }
        
        }
        return result;
    }
}
    


            
        
    

