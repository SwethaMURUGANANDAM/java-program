public class main29 {
    public static void main(String[]args){
        Student obj= new Details();
        obj.printdetails();
    }
    
}
 abstract class Student{
    abstract void printdetails();
 } 
 class Details extends Student{
    @Override
   void printdetails(){
        String name =" swetha";
        int roll=8204;
        int mark=450;
        int age=21;
        

        System.out.println(roll);
        System.out.println(mark);
        System.out.println(age);

    }
 }
