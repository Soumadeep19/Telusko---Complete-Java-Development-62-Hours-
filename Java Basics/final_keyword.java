// Final Variables (Constants) :-


class final_variable {

final int MAX_VALUE = 100;
// MAX_VALUE = 200; // Compile-time error!


final StringBuilder sb = new StringBuilder("Hello");
// sb.append(" World");    // Allowed inside main()(modifying internal state)

// sb = new StringBuilder("New"); // Compile-time error! (cannot reassign reference)
}



//  -------------------------------------------------------------------------


// Final Methods (Prevent Overriding) :- 

class Parent {
    final void display() {
        System.out.println("This is a secure method.");
    }
}

class Child extends Parent {
    // void display() { } // Compile-time error! Cannot override final method
}




//  --------------------------------------------------------------------------


// Final Classes (Prevent Inheritance):-


final class SecuritySystem {
    // Class implementation
}

// class HackSystem extends SecuritySystem { } --> Compile-time error! Cannot inherit.



//----------------------------------------------------------------------------




public class final_keyword {
    public static void main(String[] args) {

        System.out.println("final keyword in Java is a non-access modifier used to restrict modification and enforce immutability. It can be applied in three distinct contexts: variables, methods, and classes.");
        
    }
}
