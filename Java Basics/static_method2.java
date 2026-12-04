// How to access non-static variables inside a static method :- 


class MobileCompany 

{

    public String name ;
    int price ;
    static String type;      // static variable.


    public void show()      // non-static method.
    {
        System.out.println(name + " , " + price + " , " + type);
    }


    public static void show1(MobileCompany obj)    // static method accepting object to use non-static variable
    {

        System.out.println("Inside static method with static varible: " + type + " and Non-static variables: " + obj.name + obj.price);

    }

}


public class static_method2 {
    public static void main ( String args [])   
    {
        MobileCompany obj1 = new MobileCompany();
        obj1.name = "Realme";
        obj1.price = 25000;
        MobileCompany.type = "Phone";

        MobileCompany obj2 = new MobileCompany();
        obj2.name = "Samsung";
        obj2.price = 50000;
        MobileCompany.type = "Good Phone";    

        obj1.show();
        obj2.show();             

        MobileCompany.show1(obj1);    // We have to pass any 1 object to use non-static variables inside static method.

    }
}
