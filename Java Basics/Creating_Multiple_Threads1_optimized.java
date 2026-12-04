// Method 1's more optimized way to print Hi and Hello Simultaneously :- 

class P extends Thread {
    public void run(){
        for(int i=0; i<100;i++){
            System.out.println("Hi");

            try {
                Thread.sleep(10);
            }
            catch(Exception e)  {
                System.out.println(e);
            }

        }
    }
}

class Q extends Thread{
    public void run(){
        for(int i=0; i<100;i++){
            System.out.println("Hello");

             try {
                Thread.sleep(10);
            }
            catch(Exception e)  {
                System.out.println(e);
            }

        }
    }
}


public class Creating_Multiple_Threads1_optimized{
    public static void main(String[] args) {
        
        P obj1 = new P();
        Q obj2 = new Q();

        
        obj1.start();

         try {
            Thread.sleep(10);
        }
        catch(Exception e) {
            System.out.println(e);
        }

        obj2.start();

    }
}