public class RunnableEg { // Implementing Runnable using Lambda Expressions
    public static void main(String[] args) {
        Runnable r1 = () -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("From Runnable 1: " + i);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    System.out.println(e);
                }
            }
        };

        Runnable r2 = () -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("From Runnable 2: " + i);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    System.out.println(e);
                }
            }
        };

        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r2);

        t1.start();
        t2.start();
    }
}
