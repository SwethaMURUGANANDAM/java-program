public class inheritance {
    public static void main(String[] args) {
        Dog obj=new Dog();
        obj.sound();
    }
    
}
class Animal{
    void sound(){
        System.out.println("the animal creates a sound");
    }
}
class Dog extends Animal{
    
}
