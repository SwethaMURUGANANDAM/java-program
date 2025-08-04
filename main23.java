public class main23 {
    public static void main(String[] args) {
        student myobj = new student();
        System.out.println(myobj.name);
        System.out.println(myobj.roll);
        System.out.println(myobj.mark);
        myobj.student();
    }
}
class student{
    String name="swetha";
    int roll=210408;
    int mark=450;
    void student(){
        if(400<=mark){
            System.out.println("the percent is 90");
    }else if(mark<=450){
        System.out.println("the percent is 80");
    }else{
        System.out.println("the percent is 70");
    }
}
}
