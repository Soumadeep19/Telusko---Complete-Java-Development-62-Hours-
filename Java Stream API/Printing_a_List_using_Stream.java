import java.util.List;
import java.util.stream.*;
import java.util.Arrays;

// Sequential or Normal Stream :- 

public class Printing_a_List_using_Stream {
    public static void main(String[] args) {
        
        List<Integer> nums = Arrays.asList(3,4,5,6,8,9);
        nums.forEach(n -> System.out.println(n*20));

        System.out.println();   

        
        Stream<Integer> s1 = nums.stream();
        s1.forEach(n -> System.out.println(n*20));
        
    }
}