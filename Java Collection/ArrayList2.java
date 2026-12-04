import java.util.ArrayList;

public class ArrayList2 {
    public static void main(String[] args) {
        ArrayList<String> languages = new ArrayList<>();
        languages.add("JavaScript"); // Index 0
        languages.add("Java");       // Index 1
        languages.add("Python");     // Index 2

        // Retrieve the element at index 1
        String choice = languages.get(1); 
        System.out.println(choice); // Outputs: Java
    }
}
