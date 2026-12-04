// CLass inside another class.

class Outer 
{

    int age = 22;

    public void show() {
        System.out.println("Age is :- "+ age);
    }

            class Inner {
                String name = "Soumadeep";

                public void work(){
                    System.out.println("ECE Engineer:- " + name + " and his age is :- " + age); 
                    // So, we can access age variable in inner class also.
                }
            }
}

public class Inner_Class {
    public static void main (String[] args) {

        //How to access the outer class :-
        Outer obj1 = new Outer();
        obj1.show();


        //How to access the inner class :- 
        Outer.Inner obj2 = obj1.new Inner();
        obj2.work();

    }
}