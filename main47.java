public class main47 {
    public static void main(String[]args){
        Boy obj = new Boy();
        obj.run();
        obj.walk();
    }
    
}
  class Boy implements Runnable, Walkable{
    public void run(){
        System.out.println("boy is running");
    }
    public void walk(){
        System.out.println("boy is walking");
    }
}