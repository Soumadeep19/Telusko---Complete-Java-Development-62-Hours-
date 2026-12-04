// HOW TO CREATE YOUR OWN EXCEPTION IN JAVA :- 

class SoumadeepException extends Exception 
{
    public SoumadeepException ( String str)
    {
        super(str);       // this super keyword is used to pass the (str) to the Exception Class.
    }
}


public class Exception_Handling5 {
    public static void main(String[] args) {
        int i = -2;
        int j = 0;
        try 
        {
            j = 18/i;
            if(j<0)   throw new SoumadeepException("as I Dont Want Output to be Negative");
        }
        catch(SoumadeepException e)
        {
            j = Math.abs(18/i);
            System.out.println("It is converted to positive :- " + e);
        }

        finally 
        {
            System.out.println(j);
        }

        System.out.println("EXECUTION DONE");
    }
}
