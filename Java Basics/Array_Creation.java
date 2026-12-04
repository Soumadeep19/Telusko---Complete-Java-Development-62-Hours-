public class Array_Creation {
    public static void main(String args[]){

        int nums [][]= new int[3][5];

        System.out.println("Randomly Generated Matrix :- ");
        for (int i=0;i<nums.length;i++)
        {
            for(int j=0; j< nums[i].length;j++)
            {
                nums[i][j]= (int) (Math.random()*100);      //Typecasting using (int)
            }
        }

        
        for (int i=0;i<nums.length;i++)
        {
            for(int j=0; j< nums[i].length;j++)
            {
                System.out.print(nums[i][j] + " ");
            }
        System.out.println();
        }


    }
}
