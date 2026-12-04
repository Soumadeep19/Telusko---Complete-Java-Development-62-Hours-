/* 
What is Thread Safety :-  Code, a class, or a data structure is THREAD-SAFE if multiple threads can use it concurrently or synchronously without causing race conditions, data corruption, or unexpected behavior — even without external coordination from the caller.

How to Make Java Code Thread-Safe :- 

Java provides several built-in tools to prevent race conditions and achieve thread safety, as outlined in resources like GeeksforGeeks:

• Synchronization (synchronized or Lock)-> Locks a block of code or method so only one thread can execute it at a time (mutual exclusion).

• Atomic classes-> Using classes from java.util.concurrent.atomic (like AtomicInteger) guarantees that operations such as incrementing happen in a single, uninterruptible step.

• Thread-safe collections-> Replacing standard collections like HashMap or ArrayList with concurrent alternatives like ConcurrentHashMap or CopyOnWriteArrayList.

• Immutability-> Making objects unchangeable after creation (using final fields and no setters) so threads can safely read them without ever modifying state. String is an immutable data type in java.

• Avoid sharing state. Keeping variables local to a method or using ThreadLocal so each thread works on its own isolated copy. 

*/


// Solving the Race Condition of the given code and achieving Thread Safety using synchronized keyword in the method :-  


class New_Counter {
    private int count = 0;

    // Adding 'synchronized' makes this method thread-safe
    public synchronized void increment() {
        count++; 
    }

    public int getCount() {
        return count;
    }
}

public class Thread_Safety {
    public static void main(String[] args) throws InterruptedException {
            
        New_Counter shared_New_Counter = new New_Counter();

        // Task created using the Runnable interface
        Runnable incrementTask = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 10000; i++) {
                    shared_New_Counter.increment();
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

        // Expected: 20000, Actual: Always 20000
        System.out.println("Expected Count: 20000");
        System.out.println("Actual Count:   " + shared_New_Counter.getCount());
    }               
}                   