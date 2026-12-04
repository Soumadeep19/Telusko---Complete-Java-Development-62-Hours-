class Calc 
{
    public int add ( int n1, int n2 )
    {
        return (n1+n2);
    }
}

class AdvCalc extends Calc 
{ 
    public int add ( int n1, int n2 )     // child and parent both have add() with same name and parameters.
    {
        return n1+n2+1;
    }
}

public class Method_Overriding {
    public static void main (String args[]) {

        AdvCalc obj = new AdvCalc();
        int res = obj.add(4, 6);          // add() method will be overridden by the child class. 

        System.out.println(res);

    }
}
