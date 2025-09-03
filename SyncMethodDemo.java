//Write a java program to show the use of synchronized method ().

// Shared class with synchronized method
class Counter {
    private int count = 0;

    // synchronized method
    public synchronized void increment(String threadName) {
        for (int i = 1; i <= 5; i++) {
            count++;
            System.out.println(threadName + " incremented count to: " + count);
            try {
                Thread.sleep(100); // simulate some work
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public int getCount() {
        return count;
    }
}

// Thread class
class MyThread extends Thread {
    private Counter counter;
    private String threadName;

    MyThread(Counter counter, String threadName) {
        this.counter = counter;
        this.threadName = threadName;
    }

    public void run() {
        counter.increment(threadName);
    }
}

// Main class
public class SyncMethodDemo {
    public static void main(String[] args) {
        Counter counter = new Counter();

        // Create multiple threads sharing same Counter
        MyThread t1 = new MyThread(counter, "Thread-1");
        MyThread t2 = new MyThread(counter, "Thread-2");
        MyThread t3 = new MyThread(counter, "Thread-3");

        // Start threads
        t1.start();
        t2.start();
        t3.start();

        // Wait for threads to finish
        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\nFinal Count = " + counter.getCount());
    }
}
