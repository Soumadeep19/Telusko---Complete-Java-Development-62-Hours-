// The object without any reference variable or Name is known as Anonymous object. 
// We cannot reuse that same anonymous objects more than once as it does not have any reference. If we repeat that same line, a new object will be created again.


class My_Class {


    public My_Class()    // Constructor 
    {
        System.out.print("Object Created\n");
    }

    public void show() {
        System.out.print("Inside Show method");
    } 

}

public class anonymous_object {
    public static void main ( String args[]){

        // Referenced Objects that we have used till now :- 

       //  My_Class obj ;            // obj here is called reference variable , i.e. reference creation.
       //  obj = new My_Class() ;    // new My_Class() --> this is where we create the object.    
      //   obj.show() ;                      



      // Now, Understand -> Anonymous Object :- 

      new My_Class();           // object created.
      new My_Class().show();    // object created again.
    }
}


