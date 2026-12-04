// We can have multiple catch blocks when we have multiple type of exceptions but if any one exception occurs, the compiler will go directly to that type of catch block and the rest try statements will not be executed. 

public class Exception_Handling2 {
    public static void main(String[] args) {

    int i = 2;
    int j = 0;

    String str = null;
    // String str = "SOUMADEEP";

    int[] nums = new int[5];


    try 
    {
        System.out.println(18/i);               // ArithmeticException
        System.out.println(str.length());       // NullPointerException
        System.out.println(nums[10]);           // ArrayIndexOutOfBoundsException
    }

    catch(ArithmeticException e)
    {
        System.out.println("YOU CANNOT DIVIDE ANY NUMBER BY ZERO");
    }

    catch(ArrayIndexOutOfBoundsException e)
    {
        System.out.println("YOU CANNOT EXCEED ARRAY LIMIT");
    }

    catch(NullPointerException e)
    {
        System.out.println("You cannot find the length of string that is already NULL");
    }


    catch(Exception e) //Exception class is parent class and it should be mentioned always at last catch block.
    {
        System.out.println("THE EXCEPTION / RUNTIME ERROR YOU PERFORMED IS :-" + e);
    }

    finally
    {
    System.out.println("GO THROUGH THE CODE VERY CAREFULLY ");  
    }

    System.out.println("THANKS");

    }
}
