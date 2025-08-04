public class pattern {
    public static void main(String[] args){
        int rows=5;
        while(rows<6){
            int star =rows;
            while(star<6){
                System.out.print("*");
                star--;
            }
            System.out.println();
            rows--;
        }
    }

    
}
