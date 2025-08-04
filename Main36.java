class Employee {
    private String name;
    private int age;
    private int Salary;
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name= name;
    }
    public void setAge(int age){
        this.age= age;
    }
    public int getAge(){
        return age;

    }
    public void setSalary(int Salary){
        this.Salary= Salary;
    }
    public int getSalary(){
        return Salary;
    }
    
}
public class Main36{
    public static void main(String[]args){
        Employee obj=new Employee();
        obj.setName("swetha");
        obj.setAge(21);
        obj.setSalary(25000);
        System.out.println("Employee name"+obj.getName());
        System.out.println("Employee name"+obj.getAge());
        System.out.println("Employee name"+obj.getSalary());
    }
}
