// Superclass (Parent)
class Animal {

    String name;      // attribute
    
    void eat()       // method
    {
        System.out.println("This animal eats food.");
    }
}


// Subclass (Child) inheriting from Animal (Parent)
class Dog extends Animal {
    void bark() {
        System.out.println("The dog barks.");
    }
}


public class Main {
    public static void main(String[] args) {

        Dog obj1 = new Dog();
        
        // Accessing inherited field and method from Animal
        obj1.name = "Lucky"; 
        System.out.println(obj1.name);
        obj1.eat(); 
        
        // Accessing Subclass's own method
        obj1.bark(); 
    }
}
