// Example of Functional Interface using method overriding :- 


@FunctionalInterface
interface MyPhone {
    void run();
}

class Realme implements MyPhone{
    @Override 
    public void run(){
            System.out.println("In the method run()");
        }
}

public class Functional_Interface {
    public static void main(String[] args) {

        MyPhone obj = new Realme();
        obj.run();
    }
}
