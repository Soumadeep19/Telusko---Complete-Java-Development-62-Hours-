// Method 1 to create Threads :- 

// We want to run the objects simultaneously/parallely. So we have to make the objects of classes as thread.

// So we can achieve this by extending the Thread class and using start() method to call the object and naming the methods as run.

class P extends Thread {
    public void run(){
        for(int i=0; i<100;i++){
            System.out.println("Hiiii" + i );
        }
    }
}

class Q extends Thread{
    public void run(){
        for(int i=0; i<100;i++){
            System.out.println("Hello" + i);
        }
    }
}


public class Creating_Multiple_Threads1{
    public static void main(String[] args) {
        
        P obj1 = new P();
        Q obj2 = new Q();

        
        obj1.start();
        obj2.start();

    }
}