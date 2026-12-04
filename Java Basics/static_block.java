class MyClass {
    static int eng;
    int math;
    int beng;
    
    
    // Static Block :- 
    static 
    {
        eng = 90;
        System.out.println("Static block executed.");
    } 


    public MyClass()     // Constructor
    {  
        math = 34;
        beng = 34;
        System.out.println("Constructor called");
    }
    

}

public class static_block 
{
    public static void main(String[] args) {

        MyClass obj = new MyClass();
        MyClass obj2 = new MyClass();

        System.out.println(obj.math + " " + MyClass.eng + " " + obj.beng);
        System.out.println(obj2.math + " " + MyClass.eng + " " + obj2.beng);

    }
}


// So as per output, static block executes only once but constructor gets called everytime an object is created of the class. So, static block is used to initialize static variables to improve memory management, saving resources compared to repeating setup logic in every constructor.