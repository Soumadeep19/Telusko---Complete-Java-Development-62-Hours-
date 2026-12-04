import java.util.Optional;
import java.util.Arrays;
import java.util.List;


public class Optional_Class_in_Java {
    public static void main(String[] args) {

        List<String> students = Arrays.asList("Soumadeep","Subhadeep","Priyanshu","Subham");


        Optional<String> name = Optional.of(students.stream()   
                                           .filter(s -> s.contains("deep"))
                                           .findFirst()
                                           .orElse("Not found sir/madam"));
        System.out.println(name.get());
        

    

        Optional<String> name2 = Optional.of(students.stream()   
                                            .filter(s -> s.contains("xx"))
                                            .findFirst()
                                            .orElse("Not found sir/madam"));
        System.out.println(name2.get());                    
        
    }
    
}   
