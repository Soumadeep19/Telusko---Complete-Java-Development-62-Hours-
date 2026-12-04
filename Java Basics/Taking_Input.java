import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.IOException;

public class Taking_Input{
    public static void main(String[] args) throws IOException {

        BufferedReader bf = null;
        System.out.println("User Pls Enter a Number: ");

        try 
        {
        InputStreamReader in = new InputStreamReader(System.in);
        bf = new BufferedReader(in);
        int num = Integer.parseInt(bf.readLine());
        System.out.println("User input is: "+ num);
        }

        finally                      
        {
        bf.close();           // when we close any resource like BufferedReader , we always use finally block.
        }

    }
}