import java.io.FileWriter;
import java.io.IOException;
public class write {
    public static void main(String[] args)throws IOException {
        FileWriter writer = new FileWriter("example.txt");
        writer.write("Welcome to Next Future Technology");
        writer.close();
        System.out.println("Content written successfully");
        
    }
    
}
