interface Computer 
{
    void code();
}

// a single interface can be implemented by more than one class.


class Desktop implements Computer {
    public void code() {
        System.out.println("Code is running perfectly on Computer");
    }
}

class Laptop implements Computer {
    public void code(){
        System.out.println("Code is running perfectly on Laptop");
    }
}

class Developer {
    public void devApp (Computer c1)
    {
        c1.code();
    }
}


public class Need_of_Interface {
    public static void main ( String args[]){

        Computer lap = new Laptop();         // lap is an interface reference.
        Computer desk = new Desktop();      // desk is an interface reference.

        Developer dev1 = new Developer();


        dev1.devApp(lap);     // enable the loose coupling.
        dev1.devApp(desk);    // enable the loose coupling.

    } 
}
