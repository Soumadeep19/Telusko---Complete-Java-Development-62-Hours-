/* 
When to Use Which --> 

• Use an Array when you know the exact number of elements ahead of time, need maximum performance, or are working heavily with primitive numbers.

• Use an ArrayList in most everyday coding scenarios where the number of items changes or you want convenient methods to search, add, and remove data. It has slight overhead from resizing and object boxing.

*/


import java.util.ArrayList;

public class Diff_of_Array_and_ArrayList {
    public static void main(String[] args) {
            // Array: Fixed size of 3, holds primitive ints
            int[] numbers = new int[3];
            numbers[0]=10;
            numbers[1]=20;
            numbers[2]=30;
            // numbers[3]=40; // error: ArrayIndexOutOfBoundsException  

            int count = numbers.length;    // Array used .length property.
            System.out.println(count);


            // ArrayList: Dynamic size, requires Integer wrapper class
            ArrayList<Integer> list = new ArrayList<>();                    
            list.add(10);
            list.add(20);   
            list.add(30);   
            list.add(40);   
            int size = list.size();     // List used .size() method.
            System.out.println(size);

            System.out.println("Value of 3rd index : "+ list.get(3));
         

    }   
}
