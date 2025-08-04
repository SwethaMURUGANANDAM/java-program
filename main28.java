public class main28 {
    public static void main(String[] args) {
        Vehicle obj =new Car();
        obj.start();
        obj.stop();
    }
    
}
   abstract class Vehicle{
    abstract void start();
    void stop(){
        System.out.println("the vehicle is stopping");
    }

    }


class Car extends Vehicle{
    @Override
    void start(){
        System.out.println("vehicle is starting");
    }
}