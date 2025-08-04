public class heirchical {
    public static void main(String[]args){
        Son myson= new Son();
        myson.display1();
        myson.house1();
        Daughter mydaughter =new Daughter();
        mydaughter.display1();
        mydaughter.house2();
    }
    
}
class Father{
    void display1(){
        System.out.println("father two houses,both are belongs to two children");
    }
}

class Son extends Father{
    void house1(){
        System.out.println("the one house granted for son");
    }
}
class Daughter extends Father{
    void house2(){
        System.out.println("Another house granted for daughter");
    }
}

