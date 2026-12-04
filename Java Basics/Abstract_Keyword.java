abstract class Car 
{

    public abstract void drive();   // declaring an abstract method (which should be inside an abstract class).

    public void playMusic(){
        System.out.println("PLAYING MUSIC AND SONGS IN CAR");
    }
}

class Lamborghini extends Car
{
    public void drive()   //as we are extending the abstract class, we have to define all the abstract methods.

    {
        System.out.println("DRIVING LAMBORGHINI CAR");
    }

}

public class Abstract_Keyword {

    public static void main ( String [] args ){

     // Car obj = new Car();        // We Cannot create the object of Abstract Class.

        Car obj = new Lamborghini();        // We can create the object of a Concrete class i.e. a subclass which either inherits or implements all the methods.
        
        obj.playMusic();
        obj.drive();

    }
    
}
