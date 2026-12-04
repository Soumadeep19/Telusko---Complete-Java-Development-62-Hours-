public class String_Builder {
    public static void main ( String [] args){

        StringBuilder sd = new StringBuilder("Soumadeep");
        System.out.println(sd);
        System.out.println(sd.capacity());   // 16 + 9 = 25
        System.out.println(sd.isEmpty());

    }
}
