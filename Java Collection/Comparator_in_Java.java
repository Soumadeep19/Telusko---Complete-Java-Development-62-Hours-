/*
In Java, Comparator is a functional interface in the java.util package used to define custom sorting logic for objects without modifying their original class.

It is typically passed to sorting methods like Collections.sort(), Arrays.sort(), or List.sort(), as well as ordered collections like TreeSet and TreeMap.

How It Works :- The core of the interface is a single abstract method, compare(T o1, T o2), which compares two objects and returns an integer based on their relative order. 
*/

import java.util.Comparator;
import java.util.List;
import java.util.Collections;
import java.util.ArrayList;


public class Comparator_in_Java {
    public static void main(String[] args) {                
        
        List<Integer> nums = new ArrayList<>();
        nums.add(0);
        nums.add(25);
        nums.add(62);
        nums.add(81);
        nums.add(99);
        nums.add(101);

        
        // Question : Create a Custom Logic using Comparator in java where we will Sort the Nums based on their last Digit in Ascending Order :- 


        Comparator<Integer> comp = new Comparator<>()   // Anonymous Inner Class :-     
        {
            public int compare (Integer i, Integer j)   
            {
                if ((i%10)>(j%10)) 
                    return 1;      // Here return 1 means Swap them.
    
                else
                    return -1;     // Here return -1 means Dont Swap them.

            }
        };

        Collections.sort(nums, comp);

        System.out.println("Sorted Based on their Last Digit :" + "\n"+ nums);  
    }
}               
