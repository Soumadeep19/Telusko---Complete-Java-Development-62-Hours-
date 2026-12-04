import java.util.InputMismatchException;
import java.util.Scanner;

public class Taking_Input2 {
    public static void main(String[] args) {

        System.out.println("User Pls Enter a Number: ");
        Scanner sc = null;  

        try 
        {
        sc = new Scanner (System.in);
        int num = sc.nextInt();
        System.out.println("User input is : "+num); 
        }
        
        catch(InputMismatchException ime) 
        { 
            System.out.println("USER ENTERED CHARACTERS INSTEAD OF NUMBER , RETRY");
        }

        finally
        {
        sc.close();       // when we close any resource like Scanner , we always use finally block. 
        }
    }
}
