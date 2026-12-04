/*  In Java, a finally block always executes before a method exits, even if a return statement is reached inside the try or catch block.

• The try block runs first: It prepares to return the value 3.
• The finally block intercepts: Before the method finishes returning 3, the finally block runs.
• The return value is overridden: Because the finally block contains its own return 5; statement, it overrides the pending return value from the try block and returns 5 instead.

Returning a value inside a finally block is strongly discouraged in Java. It suppresses any exceptions thrown in the try or catch blocks and makes the code difficult to debug. finally{} is typically used for closing files or releasing resources.  */


public class Exception_Handling3 {
    public static void main(String[] args) {

        System.out.println(print());
    }

    public static int print()
    {
        try {
            return 3;
        }
        catch ( Exception e){
            return 4;
        }
        finally 
        {
            return 5;
        }
    }

}
