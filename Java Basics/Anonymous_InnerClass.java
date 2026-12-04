class OuterClass {
    
    public void show(){
        System.out.println("In OuterClass , and in Method show()");
    }
}


public class Anonymous_InnerClass {
    
    public static void main ( String[] args)
    {


        OuterClass obj1 = new OuterClass(){
                public void show(){
                    System.out.println("In Anonymous InnerClass, and in Method show()");
                }
        };

        obj1.show();   //the method show of OuterClass will be overridden and will call the new implementation.
    }
}
