class Human2 {

            private int age;
            private String name;

            public Human2()   //Constructor -> Its name should be same as class name and no neturn type(empty).
            {
                System.out.println("Constructor called when object is created automatically");
                age = 18;
                name = "Default Case";
            }

            public void setAge(int age){     // setter method
                this.age = age;
            }

            public int getAge(){      // getter method
                return age;
            }

            public void setName (String name){
                this.name = name;   
                
            }

            public String getName(){
                return name;
            }
        }


public class Constructors {
    
    public static void main (String[] args){

        Human2 obj1 = new Human2 ();


        // obj1.setAge(22);
        // obj1.setName("Soumadeep");
        
        System.out.println(obj1.getAge());
        System.out.println(obj1.getName());

        System.err.println();
        Human2 obj2 = new Human2 ();
        Human2 obj3 = new Human2 ();
    }
}

