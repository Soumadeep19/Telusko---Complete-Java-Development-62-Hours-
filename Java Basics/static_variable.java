class Mobiles 
{
    public String name ;
    int price ;
    static String type;      // static variable

    public void show()
    {
        System.out.println(name + " , " + price + " , " + type);
    }
}


public class static_variable {
    public static void main ( String args [])   
    {
        Mobiles obj1 = new Mobiles();
        obj1.name = "Realme";
        obj1.price = 25000;
        Mobiles.type = "Phone";

        Mobiles obj2 = new Mobiles();
        obj2.name = "Samsung";
        obj2.price = 50000;
        Mobiles.type = "Good Phone";    // As the variable -> 'type' is static , so it will be common for all objects of the class. And we have to call static variable with the help of class name , not by objects.

        obj1.show();
        obj2.show();   // in both case, the value of static variable -> type will be same.

    }
}
