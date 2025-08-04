import java.io.*;
import java.io.IOException;
public class main37 {
    static void CheckFile()throws IOException{
        FileReader myfile = new FileReader("sample.txt");
        BufferedReader bf= new BufferedReader(myfile);
        System.out.println(bf.readLine());
    }
    public static void main(String[]args){
        try{
            CheckFile();
        }
        catch(IOException e){
            System.out.println("file not found");
        }
    }
    
}
