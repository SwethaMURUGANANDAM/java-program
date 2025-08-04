public class main25 {
    /*multiple inheritance */
    public static void main(String[] args) {
        Son myobj=new Son();
        myobj.grandFather();
        myobj.father();
        myobj. all();
    }
    
}
class grandFather{
    void grandFather(){
        System.out.println("belongs to father");
    }
    
}
class father extends grandFather{
    void father(){
        System.out.println("belongs to son");
    }
}
class Son extends father{
    void all(){
        System.out.println("credits from family");
    }
}
