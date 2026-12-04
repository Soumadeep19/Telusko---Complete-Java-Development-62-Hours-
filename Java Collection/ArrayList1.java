import java.util.List;
import java.util.ArrayList;

public class ArrayList1 {
    public static void main(String[] args) {
        
        // The class which implements the List Interface is ArrayList.
        List<Integer> nums = new ArrayList<Integer>();
        
        nums.add(20);
        nums.add(21);
        nums.add(25);
        nums.add(99);
        nums.add(99);
        nums.add(99);       //  ArrayList supports duplicate values.

        for(int each : nums)
        {
            System.out.println(each);
        }

        System.out.println("The 1st element is "+ nums.get(0));
        System.out.println("Index of last element is "+ nums.indexOf(99));
    }
}
