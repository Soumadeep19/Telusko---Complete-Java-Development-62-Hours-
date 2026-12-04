// This is Achieved with Method Overloading. ( Inheritance is must required).


// Superclass
class Animal {
    void makeSound() {
        System.out.println("The animal makes a sound");
    }
}

// Subclass 1
class Dog extends Animal {
    @Override
    void makeSound() {
        System.out.println("The dog barks: Woof! Woof!");
    }
}

// Subclass 2
class Cat extends Animal {
    @Override
    void makeSound() {
        System.out.println("The cat meows: Meow! Meow!");
    }
}

public class Main {
    public static void main(String[] args) {


        // Reference variable i.e. myAnimal is of Parent type Animal, but objects are subclasses or childclasses.
        Animal myAnimal;
        
        
        myAnimal = new Dog();
        // JVM resolves this to Dog's makeSound() at runtime
        myAnimal.makeSound(); 
        
        myAnimal = new Cat();
        // JVM resolves this to Cat's makeSound() at runtime
        myAnimal.makeSound(); 
        
        myAnimal = new Animal();
        // JVM resolves this to Animal's makeSound() at runtime
        myAnimal.makeSound(); 
    }
}
