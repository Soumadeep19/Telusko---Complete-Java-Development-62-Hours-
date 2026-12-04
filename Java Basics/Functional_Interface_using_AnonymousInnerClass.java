// Example of Functional Interface using Annonymous Inner Class :- 

@FunctionalInterface
interface Calci {

    // The single abstract method
    int calculate(int a, int b);

}

public class Functional_Interface_using_AnonymousInnerClass {

    public static void main(String[] args) {

        // Implementing the SAM interface using an anonymous inner class

        Calci add = new Calci() {

            public int calculate(int a, int b) 
            {
                return a + b;
            }
        };

        System.out.println(add.calculate(5, 3));  // Outputs: 8
    }
}
