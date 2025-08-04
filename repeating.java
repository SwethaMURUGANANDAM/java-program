public class repeating{
    public static void main(String[]args){
        int r=4;
        for(int i=1;i<=r;i++){
            for(int j=1;j<=i;j++){
            
                if(i==j){
                    System.out.print(j);
                    System.out.println();
                }else if(i!=j){
                    System.out.print(i);
                }
            }
        
        }
    }
}