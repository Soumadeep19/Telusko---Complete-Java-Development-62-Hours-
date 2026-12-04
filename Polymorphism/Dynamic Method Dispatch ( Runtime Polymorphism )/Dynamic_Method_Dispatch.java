class Computer {

    public void turnOn() {
        System.out.println("Booting up standard computer...");
    }

}

class Laptop extends Computer {

    @Override
    public void turnOn() {
        System.out.println("Laptop screen lighting up quickly...");
    }

}

class Server extends Computer {

    @Override
    public void turnOn() {
        System.out.println("Server initializing massive databases...");
    }

}

public class Dynamic_Method_Dispatch {
    public static void main(String[] args) {
        
        Computer myComp;    // So myComp is a reference variable of type Computer class. 

        myComp = new Computer();
        myComp.turnOn();
    
        myComp = new Laptop();
        myComp.turnOn();  // Output: Laptop screen lighting up quickly...

        myComp = new Server();
        myComp.turnOn();  // Output: Server initializing massive databases...
    }
}

// So, the reference variable type does not matters. The thing that matters is the actual object being pointed to . For ex :- new Laptop();

// Dynamic Method Dispatch is similar to Runtime Polymorphism and it is only possible when we have Inheritance.

// And we can have child objects for the parent variable type.
