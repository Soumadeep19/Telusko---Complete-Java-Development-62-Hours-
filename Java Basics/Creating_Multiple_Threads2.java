// This method is more better than method 1. 
// Here, we have to implement the Runnable interface and also we have to create the Thread object.

class W implements Runnable {

    public void run()
    {
        for(int i=0; i<5;i++)
        {
            System.out.println("hi");
            try {
                Thread.sleep(100);
            }
            catch (Exception e) {
                System.out.println(e);
            }
        }
    } 
}


class E implements Runnable {
    public void run()
    {
        for(int i=0; i<5;i++)
        {
            System.out.println("Hello world");
            try {
                Thread.sleep(100);
            }
            catch (Exception e) {
                System.out.println(e);
            }
        }
    } 
}


public class Creating_Multiple_Threads2 {
     public static void main(String[] args) {       
        
        Runnable obj1 = new W();
        Runnable obj2 = new E();
        
        // We have to create the Threads as we have not extended Thread class. And also pass the objects. 
        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();

    }
}
