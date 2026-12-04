public class Main {
    public static void main ( String args[])
    {
        AdvCalculator obj = new AdvCalculator();
// We created the object of AdvCalculator because it have both the attributes of Calculator and AdvCalculator.

        System.out.println(obj.mul(5,3));
        System.out.println(obj.pow(5,3));
        System.out.println(obj.mod(5,3));
        System.out.println(obj.add(5,3));

    }
}
