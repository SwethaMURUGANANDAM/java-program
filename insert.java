import java.util.LinkedList;
import java.util.Scanner;
public class insert {
    public static void main(String[]args){
        LinkedList<Integer>list=new LinkedList<Integer>();
        list.add(5);
        list.add(4);
        

        int x=1;
        list.addLast(x);
        System.out.println("updatedList"+list);
    }
}
