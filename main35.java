import java.io.*;
public class main35 {
    public static void main(String[] args)throws IOException {
        FileWriter writer = new FileWriter("sample.txt",true);

        writer. write("\n this is my thanjavur district");
        writer.close();
        System.out.println("Appended Successfully");
    }
    
}
