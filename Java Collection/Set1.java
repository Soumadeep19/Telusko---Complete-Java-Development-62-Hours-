import java.util.Set;
import java.util.HashSet;


public class Set1 {
    public static void main(String[] args) {
        Set<Integer> set = new HashSet<Integer>();   
        // The class which implements the Set Interface is HashSet.

        // Set -> A collection that contains no duplicate elements. It does not support Index value and does not have get method.
        set.add(5);
        set.add(20);
        set.add(8);
        set.add(20);
        set.add(20);
        for(int each : set)
        {
            System.out.println(each);
        }

    }
}
