// Achieved with Method Overloading.    (Inheritance not required here.)

class Calculator {
    
    // Overloaded method: Takes two integers
    int add(int a, int b) {
        return a + b;
    }
    
    // Overloaded method: Takes three integers (different number of parameters)
    int add(int a, int b, int c) {
        return a + b + c;
    }
    
    // Overloaded method: Takes two doubles (different type of parameters)
    double add(double a, double b) {
        return a + b;
    }
}

public class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        
        // Compiler binds this to add(int, int) at compile time
        System.out.println("Sum of two ints: " + calc.add(10, 20));
        
        // Compiler binds this to add(int, int, int) at compile time
        System.out.println("Sum of three ints: " + calc.add(10, 20, 30));
        
        // Compiler binds this to add(double, double) at compile time
        System.out.println("Sum of two doubles: " + calc.add(5.5, 4.5));
    }
}
