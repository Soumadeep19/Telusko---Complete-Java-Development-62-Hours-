class Mobiles 
{

    public String name ;
    int price ;
    static String type;    


    public void show()      // non-static method
    {
        System.out.println(name + " , " + price + " , " + type);
    }


    public static void show1()     // static method
    {
        System.out.println("Inside static method with static varible 'type' of value : " + type);

        // we cannot access non-static variables inside a static method i.e. name and price is not accessible in this show1() static method.
    }

}


public class static_method {
    public static void main ( String args [])   
    {
        Mobiles obj1 = new Mobiles();
        obj1.name = "Realme";
        obj1.price = 25000;
        Mobiles.type = "Phone";

        Mobiles obj2 = new Mobiles();
        obj2.name = "Samsung";
        obj2.price = 50000;
        Mobiles.type = "Good Phone";    

        obj1.show();
        obj2.show();             // non-static methods to be accessed with object.methodName();

        Mobiles.show1();        // static methods to be accessed with className.methodName();


    }
}
