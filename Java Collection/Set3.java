import java.util.Set;
//import java.util.TreeSet; 
import java.util.HashSet;
import java.util.Iterator;


public class Set3 {
    public static void main(String[] args) {
        // Change HashSet to TreeSet to get sorted output   
        Set<Integer> nums = new HashSet<>();

        nums.add(62);
        nums.add(54);
        nums.add(82);
        nums.add(21);
        nums.add(62); // Duplicate - will be ignored

        // Method 1: Enhanced for-loop
        for (int n : nums) {
            System.out.println(n);
        }

        // Method 2: Using Iterator (useful for any Collection for traversing or printing the values.)
        Iterator<Integer> values = nums.iterator();
        while (values.hasNext()) {
            System.out.println(values.next());
        }
    }
}