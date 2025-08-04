public class heirchical2 {
    public static void main(String[] args) {
        Square myobj = new Square();
         myobj.Square();
         Circle myobj1=new Circle();
         myobj1.Circle();
    }
    
}
class Shape{
    int a;
    Shape(){
        a =24;
    }
}
class Square extends Shape{
    void Square(){
        System.out.println("the area of square"+(a*a));
    }
}
class Circle extends Shape{
    int r;
    Circle(){
        r=4;
    }
    void Circle(){
        System.out.println("the area of circle"+(3.14*r*r));
    }
}
