// Understanding List and Array List :- 
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

public class ListDemo {
    public static void main(String[] args) 
    {
         // Using Generics <Integer> ensures type safety (only Integers allowed). 

        List<Integer> nums = new ArrayList<>();     
        // Reference type is List (interface) , Object type is ArrayList (class).

        nums.add(6);
        nums.add(5);
        nums.add(8);
        nums.add(6);    // Duplicates are allowed


        System.out.println("Element at index 2: " + nums.get(2)); // Output: 8
        System.out.println("Index of 5: " + nums.indexOf(5));     // Output: 1


        Collections.sort(nums);  
        // Collections is a utility class with methods like Collections.sort(), Collections.reverse(), Collections.min(), and Collections.max(), etc.


        // Looping through a List
        for (int n : nums) 
        {
            System.out.println(n);
        }
    }
}

// Telusko Tip: Always use Generics (like Integer or String inside angle brackets) when creating collections. Without them, Java treats everything as an Object, which can cause runtime bugs instead of compile-time errors.