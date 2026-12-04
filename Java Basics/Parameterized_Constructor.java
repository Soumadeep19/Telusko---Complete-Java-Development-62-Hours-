class Human3 {

    private int age;
    private String name;

    public Human3(int a, String b){    // Parameterized Constructor. 
        age = a;
        name = b;
    }

    public Human3(){      // Non-Parameterized or No-Argument Constructor.
        age = 1;
        name = "New Born";
    }

    public int getAge(){
        return age;
    }
    public String getName(){
        return name;
    }

}


public class Parameterized_Constructor {
    public static void main (String a[])
    
    {

        Human3 obj1 = new Human3 (22, "Soumadeep");
        System.out.println( obj1.getAge() + " " + obj1.getName() );

        Human3 obj2 = new Human3 (15, "Souravee");
        System.out.println( obj2.getAge() + " " + obj2.getName() );



        Human3 obj3 = new Human3 ();      // it will go to the Non-parameterized Constructor.
        System.out.println( obj3.getAge()+ " " + obj3.getName() );

    }
}
