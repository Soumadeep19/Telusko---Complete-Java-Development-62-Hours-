import java.util.*;

public class All_Types_of_forLoop {
    public static void main(String[] args) {
        
                                
        List<Integer> nums = Arrays.asList(4,5,6,7,8,9);

        // Using for loop :- 
        for (int i=0;i<nums.size();i++)
        {
            System.out.print(nums.get(i) +" ");
        }



        System.out.println();
        List<Integer> newNums = Arrays.asList(14,15,16,17,18,19);  

        // Using Enhanced for loop :-   
        for (int each : newNums)  
        {   
            System.out.print(each + " ");
        }


    
        System.out.println();
        List<Integer> numbers = Arrays.asList(24,25,26,27,28,29);

        // Using forEach loop :- ( Introduced in java 1.8 )
        numbers.forEach( n -> System.out.print(n + " ") );              

    }
}
