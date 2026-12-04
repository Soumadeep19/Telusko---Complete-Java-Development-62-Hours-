// Now, we will use a Delay using Thread.sleep() method to visualize the speed of them more clearly :- 

import java.util.*;

public class Parallel_Stream3 {
    public static void main(String[] args) {

        List<Integer> nums = new ArrayList<>(10000);
        Random r1 = new Random();
        for(int i = 1; i<=10_000; i++)
        {
            nums.add(r1.nextInt(100));
        }   


        long startTime = System.currentTimeMillis();
        int sum  =  nums.stream()
                        .mapToInt(i -> {
                            try {
                                Thread.sleep(1);
                            } catch(Exception e) { System.out.println("Error"); }
                        
                            return i*2;
                            })
                           .sum();     
        long endTime = System.currentTimeMillis();

        System.out.println(sum + " and Time taken by Sequential stream in ms is: " + (endTime - startTime));




        long startTime2 = System.currentTimeMillis();
        int new_sum = nums.parallelStream()
                        .mapToInt(i -> {
                            try {
                                Thread.sleep(1);
                            } catch(Exception e){System.out.println("Error");}
                            return i*2;
                        })
                        .sum(); 
        long endTime2 = System.currentTimeMillis();

        System.out.println(new_sum + " and Time taken by Parallel stream in ms is: " + (endTime2 - startTime2));    
          
    }
}
// Please Wait a bit after compiling and running , it will take sometime to print the results in terminal.