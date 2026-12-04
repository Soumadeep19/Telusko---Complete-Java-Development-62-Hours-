import java.util.*;

class PQRS 
{
    int x = 10;
//  var y = 20;     // error because LVTI -> 'var' is not allowed here as this is Instance variable.
}


public class LVTI {

    public static void main(String[] args) {
        
        int a =10;
        var b =20;   // This is LVTI and Type will be assigned at Compile-Time.So,it is still Statically Typed.
        System.out.println(a+b);

        int c;     // This is allowed
     // var d;     // This is not allowed as the Type is must to be assigned in var at Compile-Time.


     // Var is not a reserved keyword. We can use it both as a Keyword for LVTI and also as a Variable Name. 
     String var = "SOUMADEEP";
     System.out.println(var); 

     var str = "SOUMADEEP PUTATUNDA";
     System.out.println(str);


     // We can also use it with Arrays :- 

     int nums[] = new int [10];
     nums[0] = 9;

     var rollno = new int[10]; 
     rollno[0]= 41;


     // We can also use it with ArrayList :- 

  // List<Integer> obj = new ArrayList<Integer>();
     var obj = new ArrayList<Integer>();
     obj.add(10);
     obj.add(20);
     System.out.println(obj);

    }
}

// class var {  System.out.println("HELLO");  }    
// But var can't be used a class name because 'var' is a restricted type name and cannot be used for type declarations.

