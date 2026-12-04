// To Understand how Parallel Stream works, we need Huge Amount of Data. So, atfirst we have to create it :- 

import java.util.*;

public class Parallel_Stream {
    public static void main(String[] args) 
    {
        
        // Atfirst, create a List of 10000 random integers :- 
        List<Integer> nums = new ArrayList<>(10000);
        Random r1 = new Random();
        for(int i = 1; i<=10_000; i++)
        {
            nums.add(r1.nextInt(100));
        }



        // Atfirst lets visualize it using 2 methods of normal i.e. Sequential stream :- 

        int sum1 = nums.stream()
                        .map(i -> i*2)
                        .reduce( 0 ,(c,e) -> c+e);
        int sum2 = nums.stream()
                        .mapToInt(i -> i*2)     
                        .sum();
// map() works with objects, such as Integer.    mapToInt() converts the stream into an IntStream.  


        // Now , we will use Parallel Stream :-

        int sum3 = nums.parallelStream()
                        .mapToInt(i -> i*2)
                        .sum();


        System.out.println(sum1 + "   <->   " + sum2 + "   <->  " + sum3);


        // Now, how will we know the difference of speed between the Sequential Stream and Parallel Stream is by setting the timer using the methods :- 

        long startTime = System.nanoTime();
        int sum4 = nums.stream()
                        .mapToInt(i -> i*2)
                        .sum(); 
        long endTime = System.nanoTime();

        System.out.println(sum4 + " and Time taken by Sequential stream in ns is: " + (endTime - startTime));


        
        long startTime2 = System.nanoTime();
        int sum5 = nums.parallelStream()    
                        .mapToInt(i -> i*2)
                        .sum(); 
        long endTime2 = System.nanoTime();

        System.out.println(sum5 + " and Time taken by Parallel stream in ns is: " + (endTime2 - startTime2));





    }                   
}
