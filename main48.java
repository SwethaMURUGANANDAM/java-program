class Mythread extends Thread{
    public void run(){
        for(int i=1;i<=5;i++){
            System.out.println("Thread"+i);
        }
        try{
            Thread.sleep(500);
        }
        catch(InterruptedException e){
            System.out.println(e);
        }
    }
}
public class main48{
    public static void main (String[]args){
        Mythread t1 =new Mythread();
        t1.start();
        for(int i=1;i<=5;i++){
            System.out.println("main"+i);
        }
        try{
            Thread.sleep(500);
        }
        catch(InterruptedException e){
            System.out.println(e);
        }

    }
}
