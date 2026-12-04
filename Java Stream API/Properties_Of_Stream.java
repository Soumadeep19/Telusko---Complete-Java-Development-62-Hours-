import java.util.List;
import java.util.stream.*;
import java.util.Arrays;

public class Properties_Of_Stream {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        
        // First stream: prints all numbers 
        Stream<Integer> s1 = nums.stream();
        s1.forEach(n -> System.out.print(n));
        

        System.out.println();
        // Create a fresh stream from the list for the second operation because we can't Re-Use any stream.
        // In Java, a Stream is designed to be used only once. Once a terminal operation (like forEach(), collect(), or count()) is executed on a stream, that stream is closed and cannot be reused.



        //Stream<Integer> s2 = s1.filter(n -> n % 2 == 0);  --> This will throw error as s1 is already used.
        Stream<Integer> s2 = nums.stream().filter(n -> n%2 ==0);
        s2.forEach(n -> System.out.println(n)); 

        System.out.println();


        Stream<Integer> s3 = nums.stream().map(n -> n*2);
        s3.forEach(n -> System.out.println(n));

                                    
    }
}

