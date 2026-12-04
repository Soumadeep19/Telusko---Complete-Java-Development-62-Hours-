import java.util.HashMap;
import java.util.Map;

public class Map1 {
        public static void main(String[] args) {
            Map<String,Integer> students = new HashMap<>();
            
            students.put("Soumadeep",100);
            students.put("Soumadeep",90);  // Value will be updated 
            students.put("Harsh",90);
            students.put("Navin",10);


            System.out.println(students);
            System.out.println();


            System.out.println(students.get("Navin"));   // 10
            System.out.println();


            System.out.println(students.keySet());    // It will give all the keys 
            System.out.println();

            System.out.println(students.values());    // It will give all the values
            System.out.println();


            for(String each : students.keySet())
            {
                System.out.println(each + " : " + students.get(each));    
            }
            System.out.println();   
           
        }
}
