// Exception ( Runtime error ) Handling using try-catch block

public class Exception_Handling1 {
    public static void main(String[] args) {

        int i = 1;      // This line will cause no error so try block will execute only (no catch executed).

     // int i = 0;      // This Line will cause exception and catch block will be activated.

        int j = 0;

        try 
        {
            j = 16/i;
        }
        catch (Exception obj)    // obj is the object which catches the exception thrown by JVM when try fails.
        {
            System.out.println("SOMETHING WENT WRONG :- " + obj);
        }

        // finally block always executes , it does not depends on whether there is any exception or not.
        finally     
        {
        System.out.println(j);
        }


        System.out.println("BYE");

    }
}
