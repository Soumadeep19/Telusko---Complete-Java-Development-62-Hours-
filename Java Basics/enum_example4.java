public class enum_example4 {
    public static void main(String[] args) {}
}

/* 

Built-in Enum Methods :- 

As java treats enum as a class, so we get several methods to use with enum.
Because every enum inherits from java.lang.Enum, you get several useful methods automatically:


• values() --> Returns an array containing all constants in the order they were declared, which is useful for loops.

• valueOf(String name) --> Returns the enum constant matching the exact string name, or throws an IllegalArgumentException if it does not exist.

• ordinal() --> Returns the zero-based position of the constant in its enum declaration.

• name() --> Returns the exact name of the constant as a string. 
*/
