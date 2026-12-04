public class Main {
    public static void main ( String args[])
    {
        VeryAdvCalc obj = new VeryAdvCalc();
        
// We created the object of veryAdvCalc because it have all the attributes of Calculator , AdvCalculator and VeryAdvCalc. This is an example of MultiLevel Inheritance.

        System.out.println(obj.mul(5,3));
        System.out.println(obj.pow(5,3));
        System.out.println(obj.mod(5,3));
        System.out.println(obj.add(5,3));
        System.out.println(obj.sin(90));
        System.out.println(obj.tan(45));

    }
}
