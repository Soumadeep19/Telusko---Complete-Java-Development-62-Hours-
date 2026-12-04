enum Status         
{
    PENDING,
    RUNNING,
    SUCCESS,
    FAILED
}
// Status is enum here and we can also assume it as a class & the PENDING, SUCCESS, etc are Named Constants or we can assume those as objects also.


public class enum_example2 {
    public static void main(String[] args) {
    
        Status current = Status.RUNNING;

        System.out.println(current.ordinal());     // print the order of RUNNING constant.


        switch (current) 
        {
            case PENDING:
                System.out.println("Waiting to start...");
                break;
        
            case RUNNING:
                System.out.println("Process is active.");
                break;
        
            case SUCCESS:
                System.out.println("Completed!");
                break;
    
            case FAILED:
                System.out.println("An error occurred.");
                break;
        }



        // how to print all the named constants using loop :-

        Status[] arr = Status.values();
        for(Status s : arr)
        {
            System.out.println(s + " " + s.ordinal());
        }

    }
}
