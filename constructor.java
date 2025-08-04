public class constructor {
    public static void main(String[] args) {
        student std =new student("raja",21);
        std.display();
    }
    
}
class student{
    String name;
    int age;
    student(String name,int age){
       this. name= name;
      this.  age= age;
    }
        void display(){
            System.out.println("student name:"+name+"student age:"+age);
        }
    }

