class A{
    public void show1(){
        System.out.println("In Class A , Method show1 ");
    }
}

class B extends A {
    public void show2(){
        System.out.println("In Class B , Method show2 ");
    }
}


public class Upcasting_and_Downcasting {
    public static void main(String[] args) {
        
        A obj = new B();  // Upcasting
        obj.show1();        


        B obj1 = (B) obj;   //Downcasting
        obj1.show2();    
    }
    
}

// So, we can create a Parent Reference and Child Object i.e. Upcasting and we can also come back to the Child Reference i.e. Downcasting.