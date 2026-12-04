class Student {
    int roll_no;     // These are instance variables as they are inside a Class , not inside a method. 
    int marks;
    String name;
}

public class Array_of_Objects {
    public static void main(String[] args) {

        Student s1 = new Student();   // Creating a object s1 of Student class.
        s1.name = "Soumadeep";
        s1.roll_no = 77;
        s1.marks = 100;

        Student s2 = new Student();
        s2.name = "Rahul";
        s2.roll_no = 78;
        s2.marks = 99;

        Student s3 = new Student();
        s3.name = "Subhodip";
        s3.roll_no = 76;
        s3.marks = 98;

        Student students[] = new Student[3];   // Creation of Array of Object.
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;

        // for (int i = 0; i < students.length; i++) {
        //     System.out.println(students[i].name + " -> " + students[i].marks + " -> " + students[i].roll_no);
        // }


         // using for each loop :- 
        for( Student s : students){ 
            System.out.println(s.name + ", marks -> " + s.marks + ", roll -> " + s.roll_no);
        }

    }
}
