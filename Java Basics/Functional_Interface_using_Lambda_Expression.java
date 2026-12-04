// Example of Functional Interface using Lambda Expression :- 

@FunctionalInterface
interface newCalci {

    // The single abstract method
    int calculate(int a, int b);

}


public class Functional_Interface_using_Lambda_Expression {
    public static void main(String[] args) {


        // Implementing the SAM interface using a lambda expression 


        // newCalci add = (a, b) -> {   return a + b;   };     
        newCalci add = (a, b) ->  a + b;  

        System.out.println(add.calculate(5, 3)); // Outputs: 8
    }
}
/*   Summary of All Three Approaches :-

For your notes, you now have the three primary ways to implement a functional interface in Java:

• Method Overriding (Separate Class): Best when the implementation is reusable or complex (class Realme implements MyPhone).

• Anonymous Inner Class: Useful for one-off implementations prior to Java 8, or when overriding interfaces with multiple abstract methods (new MyPhone() { ... }).

• Lambda Expression: The most concise approach for single-method functional interfaces (MyPhone obj = () -> ...). 


*/