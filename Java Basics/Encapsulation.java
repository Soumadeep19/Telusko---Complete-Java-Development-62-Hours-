class Human {

            private int age;
            private String name;   
            // age and name is declared as private instance variable. We cannot access them directly outside this Human class.


            // We can access age and name only using methods. So, defining them :- 

            public void setAge(int age){     // setter method
                this.age = age;
            }

            public int getAge(){      // getter method
                return age;
            }

            public void setName (String name){
                this.name = name;   
                // this keyword represents the current object i.e. the object which is calling the setName method.
            }

            public String getName(){
                return name;
            }
        }


public class Encapsulation {
    
    public static void main (String[] args){

        Human obj1 = new Human ();

        obj1.setAge(22);
        obj1.setName("Soumadeep");

        System.out.println(obj1.getAge());
        System.out.println(obj1.getName());


        System.out.println();


        Human obj2 = new Human ();

        obj2.setAge(15);
        obj2.setName("Souravee");

        System.out.println(obj2.getAge());
        System.out.println(obj2.getName());
    }
}

// So, we are binding or encapsulating our private Data with methods. The only way to access that data is with methods. No one from outside the world can access our data Directly. This is called Encapsulation or Data Hiding.
