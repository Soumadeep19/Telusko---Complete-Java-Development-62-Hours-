class Mobile{

    public void playGames(){
        System.out.println(" Free fire\n PUBG\n COD mobile\n");
    }

    public String Calling(int cost){
        if (cost>10)
            return " THE NUMBER IS DIALED\n";
        else 
            return " Number cannot dialed with this low cost\n";
    }

}


public class Class_and_Object_2 {
    public static void main( String args[] )
    {
        Mobile obj1 = new Mobile();    // obj1 is created of class "Mobile"

        obj1.playGames();

        System.out.println(obj1.Calling(10));
    }
}
