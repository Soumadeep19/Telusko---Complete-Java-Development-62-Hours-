enum Day 
{
    MONDAY, 
    TUESDAY, 
    WEDNESDAY, 
    THURSDAY, 
    FRIDAY, 
    SATURDAY, 
    SUNDAY
}


public class enum_example1 {
    public static void main(String[] args) {

        Day today = Day.SATURDAY;
     // Day today = Day.THURSDAY;


        // Using an enum in a switch statement
        switch (today) 
        {
            case FRIDAY:
                System.out.println("Almost the weekend!");
                break;

            case SATURDAY:
            case SUNDAY:
                System.out.println("Weekend!");
                break;

            default:
                System.out.println("Weekday.");

        }
    }
}
