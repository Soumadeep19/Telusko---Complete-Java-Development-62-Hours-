// throw keyword :- 

public class Exception_Handling4 {
    public static void main(String[] args) {

        int i = 100;  
        int j = 0;

            try
            {
            j = 18 / i;
            if (j == 0)   throw new ArithmeticException(", as output cannot be zero"); 
            }
                
            catch (ArithmeticException ae)
            {
                j = 18 / 1 ;
                System.out.println("Printing the default value: " + ae);
            }

            catch ( Exception e)
            {
                System.out.println("Something went wrong " + e );   
            }

            finally 
            {
                System.out.println(j);
                System.out.println("Execution Completed "); 
            }


            System.out.println("Bye");
    }
}
