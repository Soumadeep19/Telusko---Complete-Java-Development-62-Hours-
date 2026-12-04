
// Traditional Imperative Approach (Before Java 8)
import java.util.*;

public class StreamAPI_vs_TraditionalApproach {
    public static void main(String[] args) {

        List<String> result = Arrays.asList("Soumadeep", "Aryan", "Aakash", "Rayan", "Gautam","Sam");

        for (String name : result) 
        {
            if (name.startsWith("A")) {
                System.out.println(name.toUpperCase());
            }
        }

        
        System.out.println();


        // Declarative Stream API Approach (Java 8+)
       List<String> newresult = Arrays.asList("Soumadeep", "Aryan", "Aakash", "Rayan", "Gautam","Sam");

       List<String> filteredNames= newresult.stream()
        .filter(name -> name.startsWith("S"))
        .map(String::toUpperCase)
        .toList();

        System.out.println(filteredNames);

    }
}
