class Calculator{

    int a =50;    // a is the attribute or property or data of the class Calculator.

    public int add(int n1,int n2)  // add() is the method or behaviour or function of the class Calculator.
    {     
        return (n1 + n2);
    }
}


public class Class_and_Object {      // This is the main class because PSVM is present where EXECUTION starts.
    public static void main( String args[] )        // main is a method of void return type.
    {
        int num1 = 2;
        int num2 = 3;

        Calculator c1 = new Calculator();    // c1 is the object or instance created from Calculator class.
        int result = c1.add(num1,num2);
        System.out.println(result);
    }
}
