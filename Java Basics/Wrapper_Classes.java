public class Wrapper_Classes {

    public static void main(String[] args) {

        int num = 7 ;   // primitive data type like int.

        
        // Wrapper Classes like Integer Class :- 
        Integer num1 = new Integer(num);   // Deprecated Syntax since java 9 but it is correct. (Boxing)
        Integer num2 = num ;   // Auto-boxing i.e. primitive type to object type.

        System.out.println(num1);
        System.out.println(num2);




        int num3 = num1.intValue();  // Unboxing i.e. object type to primitive data type.
        System.out.println(num3);
        int num4 = num1;    // Auto-unboxing.
        System.err.println(num4);


        String str = "12";
        int num5 = Integer.parseInt(str); // One more feature of Integer Wrapper class that converts str to int
        System.out.println(num5);


    }
}
