// Here, in this file we will use stream in a much more easier way :- 

import java.util.List;
import java.util.Arrays;

public class Properties_Of_Stream_2 {
    public static void main(String[] args) {
        
        List<Integer> nums = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        
        int result = nums.stream()
                         .filter(n -> n%2 == 0)
                         .mapToInt(n -> n*2)    
                         .reduce(0,(c,e) -> c+e); 
                         
                         //.reduce combines all elements in a stream into a single final sum by repeatedly adding each element to a running total, making it a valid terminal operation

        System.out.println(result);
    }
}
