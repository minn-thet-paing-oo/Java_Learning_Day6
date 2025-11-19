public class ThreadSafe {

    public static void main(String[] args) {
        Counter counter = new Counter(); // Shared Counter Instance

        // Create multiple threads that increment the count
        Thread t1 = new Thread(() -> { // Lambda expression for Runnable override
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        });

        Thread t2 = new Thread(() -> { // Lambda expression for Runnable override
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        });

        t1.start(); // Start both threads
        t2.start();// Start both threads

        try {
            t1.join();// Wait for both threads to finish
            t2.join();// Wait for both threads to finish
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        // Print the final count
        System.out.println("Final count: " + counter.getCount());
    }
}
