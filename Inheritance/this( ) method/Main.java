// this () :-  this() method executes the constructor of the same class. It is used when there are more than one constructor in same class.

// In contrast, super() keyword executes the constructor of the super class. 

class A

{
    public A()
    {
    super ();    
    System.out.println("Inside A's Constructor with No Parameter ");
    }

    public A(int a)
    {
    super ();
    System.out.println("Inside A's Constructor with Parameter ");
    }

}

class B extends A {

    public B()
    {
        super();
        System.out.println("Inside B's Constructor with No Parameter ");
    }

    public B(int b)
    {

        this();  
        System.out.println("Inside B's Constructor with Parameter ");  
    }
}

public class Main 
{
    public static void main ( String args [])
    {

        new B(5); 

    }
}

