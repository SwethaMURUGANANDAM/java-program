import java.io.BufferedReader;
import java.io.IOException;
import java.io.FileReader;
public class main27{
    static void CheckFile()throws IOException{
        FileReader myfile = new FileReader("sample.txt");
        BufferedReader bf = new BufferedReader(myfile);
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

