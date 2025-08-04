class MyRunnable implements Runnable {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Runnable Thread " + i);
            try {
                Thread.sleep(500); // Sleep inside the loop for proper execution delay
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

public class RunnableExample { // Renamed to avoid conflict with Java's built-in Runnable interface
    public static void main(String[] args) {
        MyRunnable obj = new MyRunnable();
        Thread t1 = new Thread(obj); // Pass obj to Thread constructor
        t1.start(); // Start the thread

        for (int i = 1; i <= 5; i++) {
            System.out.println("Main Thread " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}
