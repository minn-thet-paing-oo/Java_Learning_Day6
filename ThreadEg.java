class A extends Thread { // Thread A definition 
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("From Thread A: " + i);
            try { // Sleep for 500 milliseconds because thread execution is fast
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}
class B extends Thread { // Thread B definition
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("From Thread B: " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}
public class ThreadEg {
    public static void main(String[] args) {
        A threadA = new A();
        threadA.start();
        B threadB = new B();
        threadB.start();
    }
}
