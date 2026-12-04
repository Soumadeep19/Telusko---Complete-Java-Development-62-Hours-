// To explicitly write the super() keyword is not mandatory as it already invoked in the 1st line when a constructor is defined. But if it is a Parameterized Super(int) then we have to manually write it mandatorily.



class A extends Object    // Object class is automatically extended from java.lang.Object if it does not explicitly extends another class.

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
        //super();      // this will call A's Default Constructor.
        super(5);    // this will call A's Parameterized Constructor.
        System.out.println("Inside B's Constructor with Parameter ");  
    }
}

public class Main 
{
    public static void main ( String args [])
    {

        new B();

        System.out.println();

        new B(5); 

    }
}

