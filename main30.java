public class main30 {
    public static void main(String[] args) {
        Colour obj1 =new Colour();
        obj1.Features();
        Name obj2= new Name();
        obj2.Features();
    }
    
}
class Car{
    void Features(){
        System.out.println("the car features");
    }
}
class Colour extends Car{
    @Override
    void Features(){
        System.out.println(" the color is black");
    }

    }
class Name extends Car{
    @Override
    void Features(){
        System.out.println("the name is volvo");
    }
}
