
// Enhanced For Loop / For-each loop is used to sequentially traverse elements in Standard Arrays and Java collections. 


public class forEach_loop {
    public static void main ( String args[]){

        int arr[] = new int [3];
        arr[0]= (int) (Math.random()*100);
        arr[1]= (int) (Math.random()*100);
        arr[2]= (int) (Math.random()*100);

        // for each loop or Enhanced For Loop :- 

        for (int n : arr)  // n is a variable that will hold a single value of arr.It will change in every itr.
        {
            System.out.println(n);
        }
    }
}
