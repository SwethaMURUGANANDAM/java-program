public class main24 {
    public static void main(String[]args){
        Circle obj= new Circle();
        obj.Circle();
        Circle obj1= new Circle(10);
        obj1.Perimeter();
    }
    
}
class Circle{
    int radius;
    Circle(){
      this. radius= 400;



    }

    Circle(int r){
       this. radius=r;

    }
    void Circle(){
        System.out.println("area of circle"+(3.14*radius*radius));

    }
    void Perimeter(){
        System.out.println("perimeter of circle"+(2*3.14*radius));
    }
}
