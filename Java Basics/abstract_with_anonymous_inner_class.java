abstract class A {
    public abstract void show();    // show() method is abstract.
    public abstract void config();    // config() method is also abstract.
}


public class abstract_with_anonymous_inner_class {
    public static void main (String args[]){

        A obj = new A()
        {  
            // defining the anonymous inner class which is the implementation of abstract class.
            public void show()
            {
                System.out.println("inside method show()");
            }
            public void config()
            {
                System.out.println("inside method config()");
            }
        };


        obj.show();     // here obj is the object of anonymous inner class.
        obj.config();
    }
}

// This concept is used in Interfaces and also for abstract class which is used only once.