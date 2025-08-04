public class index{
    public static void main(String[] args) {
        int a[]={5,6,7,8,9,3};
        int t=7;
        int result=findIndex(a,t);
        System.out.println(result);
        
    }
    public static int findIndex(int a[],int t){
        if(a==null){
            return -1;
        }
        int len=a.length;
        int i=0;
        while(i<len){
            if(a[i]==t){
                return i;
            }
            i++;
        }
        return -1;
    }
}
    
