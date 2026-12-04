import java.util.Arrays;
import java.util.List;

public class Method_Reference {
    public static void main(String[] args) {
        
        List<String> names = Arrays.asList("Soumadeep","Souravee");

        // Without using Method Reference :-                    
        List<String> upperNames = names.stream()
                                       .map(str -> str.toUpperCase())
                                       .toList();
        System.out.println(upperNames);


        List<String> names2 = Arrays.asList("Soumadeep2","Souravee2");


        //Using Method Reference :-
        List<String> uNames= names2.stream()
                            .map(String :: toUpperCase) // just mention the method name , not even the brackets
                            .toList();           
        System.out.println(uNames);
                            
    }
}
