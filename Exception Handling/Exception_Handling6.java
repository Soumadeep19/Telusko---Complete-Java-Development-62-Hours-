// How throws keyword works :- 

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;


public class Exception_Handling6 {

    // This readDocument() method uses 'throws' to warn the caller that the file might be missing.It does NOT handle the error itself.


    public static void readDocument(String fileName) throws FileNotFoundException 
    {
        File file = new File(fileName);
        Scanner reader = new Scanner(file);   // Risky line that can throw FileNotFoundException
        System.out.println("File opened successfully!");
        reader.close();
    }

    public static void main(String[] args) {
        // Because readDocument() method declared 'throws', main() MUST handle it using try-catch.

        try 
        {
            readDocument("missing_notes.txt");    // Here, this txt file is missing.
        } 
        catch (FileNotFoundException e) 
        {
            System.out.println("Handled in main: Could not find that file. Please check the name.");
        }
        
    }
}
