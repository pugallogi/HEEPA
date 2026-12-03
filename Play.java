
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
        boolean bolLoop=true;
        
        System.out.println("Hello there what is your name?");
        
        //populating strUserInput with users response
        strUserInput = new Scanner(System.in).nextLine();
        Gambler G1 = new Gambler(strUserInput);
        
        //outputting welcome screen
        System.out.println("Welcome to HEEPA BlackJack " + G1.strPlayerName);
        
        System.out.println("You have 500 to play with courtesy of us");
        
        do
        {
            System.out.println("Current Money: ");
            
            
            
        }while(bolLoop);
    }
}