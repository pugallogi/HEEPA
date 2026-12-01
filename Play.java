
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
    public static void main(String args[]){
        //creating a string variable to hold users input
        String strUserInput;
        
        //outputting a question for the users name
        System.out.println("Hello there what is your name?");
        
        //populating strUserInput with users response
        strUserInput = new Scanner(System.in).nextLine();
        Person P1 = new Person(strUserInput);
        
        //outputting welcome screen
        System.out.println("Welcome to HEEPA BlackJack " + P1.strPlayerName);

    }
}