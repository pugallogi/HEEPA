
/**
 * Write a description of class Play here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class Play
{
    public static void main(String args[])
    {
        String strUserInput;
         
        System.out.println("Hello there what is your name?");
        strUserInput = new Scanner(System.in).nextLine();
        Person P1 = new Person(strUserInput);
        
        System.out.println("Welcome to BlackJack " + P1.strPlayerName);
        
    }
}