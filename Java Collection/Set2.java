import java.util.Set;
import java.util.TreeSet;


public class Set2 {
    public static void main(String[] args) {

//      Collection<Integer> set = new TreeSet<Integer>();    // We can also use Collection instead of Set
        Set<Integer> set = new TreeSet<Integer>();   
        

        // TreeSet is a class which implements Set interface but stores element in Sorted Order automatically.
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
