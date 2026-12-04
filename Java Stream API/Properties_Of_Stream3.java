import java.util.List;
import java.util.stream.Stream;
import java.util.Arrays;

public class Properties_Of_Stream3 {
    public static void main(String[] args) {
        
        List<Integer> nums = Arrays.asList(33,17,18,2,3,0,1,-20,-78);
        
        Stream<Integer> sortedValues = nums.stream()
                                           .filter(n -> n%2 ==0)
                                           .sorted();

        sortedValues.forEach(n -> System.out.println(n));

    }
}
 