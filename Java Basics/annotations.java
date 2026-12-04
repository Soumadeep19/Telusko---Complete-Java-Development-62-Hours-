// Parent class (Superclass)
class Animal {
    public void makeSound() {
        System.out.println("The animal makes a sound.");
    }
}

// Child class (Subclass)
class Dog extends Animal {
    
    // Tells the compiler we intend to override makeSound() from Animal
    @Override
    public void makeSound() {
        System.out.println("The dog barks: Woof!");
    }
}

public class annotations {
    public static void main(String[] args) {
        
        Animal myDog = new Dog();
        myDog.makeSound();
    }
}
