enum Condition{
    PENDING, ACTIVE, INACTIVE, ERROR
}


public class enum_example3 {
    public static void main(String[] args) {
        
        Condition c = Condition.ERROR;

        System.out.println(c.name());     // Returns the exact name of the constant as a string.


        if(c == Condition.ACTIVE) {
            System.out.println("SERVER RESPONDED THAT PROCESS IS ACTIVE");
        }

        else if(c == Condition.INACTIVE) {
            System.out.println("SERVER RESPONDED THAT PROCESS IS INACTIVE");
        }

        else if(c == Condition.PENDING) {
            System.out.println("SERVER RESPONDED THAT PROCESS IS PENDING");
        }

        else {
            System.out.println("ERROR PROCESS FROM SERVER OR CLIENT SIDE");
        }

    }
}
