import java.io.File;
public class delete {
    public static void main(String[] args) {
        File myFile = new File("example.txt");
        if(myFile.delete()){
            System.out.println("delete the file"+myFile.getName());
        }else{
            System.out.println("failed to delete the file");
        }
    }
    
}
