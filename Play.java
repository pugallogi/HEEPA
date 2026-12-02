
/**
 * Write a description of class Play here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
//importing scanner 
import java.util.Scanner;
public class Play
{
    public static void play()
    {
        String strUserInput;
        
        System.out.println("Hello there what is your name?");
        
        //populating strUserInput with users response
        strUserInput = new Scanner(System.in).nextLine();
        Person P1 = new Person(strUserInput);
        
<<<<<<< HEAD
        //outputting welcome screen
        System.out.println("Welcome to HEEPA BlackJack " + P1.strPlayerName);
=======
        System.out.println("Welcome to BlackJack " + P1.strPlayerName);
>>>>>>> 229e5c7e20ba7ffe4e5792d6d503f5163d4b1c6a
        
<<<<<<< HEAD
        System.out.println("Welcome to BlackJack " + P1.strPlayerName);
        

=======
>>>>>>> 229e5c7e20ba7ffe4e5792d6d503f5163d4b1c6a
    }
}