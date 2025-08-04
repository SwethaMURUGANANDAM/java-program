public class overloading {
    public static void main(String[] args) {
        Rectangle obj= new Rectangle();
            obj.area();
        Rectangle obj1 =new Rectangle(6,3);
        obj1.area();
    }
    
}
class Rectangle{
    int length;
    int width;
    Rectangle(){
        length=4;
        width=5;
    }
    Rectangle(int l,int w){
        length=l;
        width=w;
    }
    void area(){
        System.out.println("area of rect"+(length*width));
    }
}
