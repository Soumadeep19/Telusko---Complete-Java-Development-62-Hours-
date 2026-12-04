/* In Java multithreading, a RACE CONDITION is a bug where multiple threads access and modify shared data simultaneously, making the final outcome depend on unpredictable thread timing, whereas THREAD SAFETY is a property ensuring that code behaves correctly and consistently when accessed by multiple threads at the same time.


What is a Race Condition ----> 

A race condition happens when two or more threads "race" to read and update the same shared variable or object without coordination. Because the Java thread scheduler pauses and switches between threads unpredictably, operations can overlap and corrupt data.

• How it happens (Example). Consider a simple counter doing count++. Although it looks like one step, the CPU executes it as three steps: read count, add 1, and write the new value back.

• The clash. If count is 0, Thread A might read 0 and pause. Thread B then reads 0, adds 1, and writes 1. When Thread A resumes, it still thinks count was 0, adds 1, and overwrites the value with 1 instead of 2.

• Common patterns. Race conditions usually appear as Read-Modify-Write (like count++) or Check-Then-Act (e.g., checking if a map key exists before inserting it, while another thread inserts it first).

• Broader nuance. Developers on Stack Overflow note a subtle distinction between a DATA RACE (unsynchronized memory reads/writes) and a RACE CONDITION (any timing flaw that breaks program logic, even if individual operations are synchronized).  

*/

 
//  Example of a code where Race Condition is observed :- 


class Counter  {
    private int count = 0;

    // Non-synchronized method that causes a race condition
    public void increment() {
        count++;    // Not an atomic operation (Read -> Modify -> Write)
    }

    public int getCount() {
        return count;
    }
}

public class Race_Condition_in_Multithreading {
    public static void main(String[] args) throws InterruptedException {
        Counter sharedCounter = new Counter();

        // Task created using the Runnable interface
        Runnable incrementTask = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 10000; i++) {
                    sharedCounter.increment();
                }
            }
        };

        // Creating two threads using the Runnable instance
        Thread thread1 = new Thread(incrementTask);
        Thread thread2 = new Thread(incrementTask);

        // Start both threads
        thread1.start();
        thread2.start();

        // Wait for both threads to finish execution
        thread1.join();
        thread2.join();

        // Expected: 20000, Actual: Usually less than 20000
        System.out.println("Expected Count: 20000");
        System.out.println("Actual Count:   " + sharedCounter.getCount());
    }
}

