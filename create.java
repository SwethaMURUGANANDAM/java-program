import java.io.File;
import java.io.IOException;

public class create {
    public static void main(String[]args){
        try{
            File myfile = new File("example.txt");
            if(myfile.createNewFile()){
                System.out.println("file created"+myfile.getName());
            }else{
                System.out.println("file already exits");
            }
        }
        catch(IOException e){
            System.out.println("an error occured based on exception");
        }
    }
    
}
