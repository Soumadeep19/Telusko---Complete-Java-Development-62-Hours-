import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Supplier;
import java.util.stream.Collectors;

// A simple class with three overloaded constructors to demonstrate how Java picks the right constructor automatically.

class Student {
    String name;
    int grade;

    // Constructor 1: Takes NO arguments
    public Student() {
        this.name = "Unknown";
        this.grade = 0;
    }

    // Constructor 2: Takes ONE argument (String)
    public Student(String name) {
        this.name = name;
        this.grade = 100; // Assigns a default grade
    }

    // Constructor 3: Takes TWO arguments (String, int)
    public Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    // Formats the object cleanly when printed using System.out.println()
    @Override
    public String toString() {
        return "Student{name='" + name + "', grade=" + grade + "}";
    }
}

public class Constructor_Reference {                    
    public static void main(String[] args) {
        
        // EXAMPLE 1: No-Argument Constructor using Supplier<T>
        // Supplier<Student> has a method: Student get() (takes nothing, returns Student).
        // Java matches this signature to Constructor 1: public Student().
        // NOTE: This line does NOT create the object yet; it just stores the reference.

        Supplier<Student> defaultStudent = Student::new;
        
        // Calling .get() triggers the constructor and creates the actual object.
        Student s1 = defaultStudent.get(); 
        System.out.println("Default: " + s1);


        
        // EXAMPLE 2: Two-Argument Constructor using BiFunction<T, U, R>
        // BiFunction<String, Integer, Student> has a method: Student apply(String, Integer).
        // Java matches this signature to Constructor 3: public Student(String, int).

        BiFunction<String, Integer, Student> customStudent = Student::new;
        
        // Calling .apply() passes the two arguments into the constructor and returns the object.
        Student s2 = customStudent.apply("Rahul", 95); 
        System.out.println("Custom:  " + s2);


       
        // EXAMPLE 3: One-Argument Constructor inside a Java Stream (Most Common)
        // A raw list of Strings we want to convert into Student objects

        List<String> names = Arrays.asList("Priya", "Amit", "Sneha");

        List<Student> studentList = names.stream()
                // .map() expects a Function<String, Student> (takes a String, returns a Student).
                // Java matches this to Constructor 2: public Student(String name).
                // Under the hood, this is identical to writing: .map(name -> new Student(name))
                .map(Student::new) 
                // Gathers all the newly created Student objects into a new List
                .collect(Collectors.toList());

        System.out.println("\nStream Output:");
        // Prints each Student object in the list using a method reference
        studentList.forEach(System.out::println);
    }
}

/* 
Key Takeaway from the Comments :- 

Notice that Student::new is lazy—it does not build an object when you define it. It acts like a blueprint stored inside a functional interface (Supplier, BiFunction, or Function), and the object is only created in memory when you call .get(), .apply(), or run the stream.

*/