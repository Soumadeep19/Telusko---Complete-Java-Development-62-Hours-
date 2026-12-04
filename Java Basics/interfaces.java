interface X {

    // public abstract void show();

    void show ();   // by default, each and every method inside interface is public + abstract 
    void config();


    // By default, each and every variable inside interface, they are final + static. 
    int age= 22;
    String name= "Soumadeep"; 

}

class Y implements X   
// when any class implements any interface, it becomes compulsory for that class to define all the methods of interface inside that class.
{
    public void show(){
        System.out.println("Inside show() method");
    }

    public void config(){
        System.out.println("Inside config() method");
    }
}



public class interfaces {
    public static void main ( String args[]){

        X obj = new Y();
        obj.show();
        obj.config();

       // X.age = 40;       // age is final , so we cannot reassign it.

        System.out.println(X.age);  // we can directly access the variable age as it is static.
    }
}

// Interface does not have its own memory on heap. So, we can only declare final variables. What we create object for is the class which implements it, interface does not have its own memory.