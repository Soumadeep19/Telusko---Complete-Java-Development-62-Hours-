class Human {

            private int age;
            private String name;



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


public class Constructor {
    
    public static void main (String[] args){

        Human obj1 = new Human ();

        //obj1.setAge(22);
        // obj1.setName("Soumadeep");

        System.out.println(obj1.getAge());
        System.out.println(obj1.getName());
    }
}

