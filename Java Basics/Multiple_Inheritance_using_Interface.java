interface A1 
{
    void show();
    void run();
}


interface A2 
{
    void calc();
}


interface A3 extends A2    // interface -> interface = extends keyword 
{

}


class C implements A1,A3    // class -> interface = implements keyword
{
    public void show()
    {
        System.out.println("Show() method is defined");
    }

    public void run()
    {
        System.out.println("Run() method is defined");
    }

    public void calc()
    {
        System.out.println("Calc() method is defined");
    }

}



public class Multiple_Inheritance_using_Interface 
{
    public static void main(String[] args) {
        
        A1 obj = new C();      // C is the class and A1 is the interface.
        obj.show();
        obj.run();
     // obj.calc();        // obj is object refering A1 interface. So this is invalid syntax as calc() is not present in A1 interface.


        A2 obj2 = new C();    // C is the class and A2 is the interface.
        obj2.calc();
     // obj2.run();  // Again, invalid syntax as run() is not present in A2 interface

    }

}
