  class Student{
    private String name;
    private int age;
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }
    public void setAge(int age){
    
            this.age= age;
    
        }
    
        
        public int getAge(){
            return age;
        }
    }
    public class Main31{
        public static void main(String[]args){

        
        Student std =new Student();
        std.setName("ravi");
        std.setAge(21);
        System.out.println("Student name"+ std. getName());
        System.out.println("Student name"+std. getAge());

  }
}
    






