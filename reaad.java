 import java.io.*;
 import java.util.Scanner;

 public class reaad {
    public static void main(String[] args) {
        try {
            FileReader myfile = new FileReader("sample.txt");
            Scanner reader = new Scanner(myfile);
            
            while (reader.hasNextLine()) {
                String data = reader.nextLine();
                System.out.println(data);
            }
            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found.");
        }
    }
}

