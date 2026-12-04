class Calculator {


    // 1. Base method: takes two integers
    public int add(int a, int b) {
        return a + b;
    }


    // 2. Overloaded by changing the NUMBER of parameters
    public int add(int a, int b, int c) {
        return a + b + c;
    }


    // 3. Overloaded by changing the DATA TYPE of parameters
    public double add(double a, double b) {
        return a + b;
    }


    // 4. Overloaded by changing the ORDER of parameters
    public String displayReceipt(String label, double total) {
        return (label + ": $" + total);
    }

    public String displayReceipt(double total, String label) {
        return (label + ": $" + total);
    }

}


    
    public class Method_Overloading 

    {
    public static void main(String[] args) 
    
    {
        
        Calculator calc = new Calculator();

        // Compiler resolves each call to its specific implementation
        System.out.println(calc.add(5, 10));         // Calls method 1 -> Outputs 15
        System.out.println(calc.add(5, 10, 15));     // Calls method 2 -> Outputs 30
        System.out.println(calc.add(5.5, 10.5));     // Calls method 3 -> Outputs 16.0

         // Method 4 demonstration: Passing (String, double)
        System.out.println( calc.displayReceipt("Groceries", 45.50));     

        // Method 4 demonstration: Passing (double, String)
       System.out.println( calc.displayReceipt(89.99, "Electronics"));   
       
    }
}

