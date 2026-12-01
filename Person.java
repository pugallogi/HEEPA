
/**
 *Description: Super class thats going to hold the name and the cards
 *
 * @author (Pugal Logeesan)
 * @version (11/30/2026)
 */
//import ArrayList 
import java.util.ArrayList;
public class Person
{

    //creating variable string for player name 
    String strPlayerName;
    //creating a arraylist for cards based on the object card
    ArrayList<Card> cards = new ArrayList<Card>();
    
    //constructor for player name
    Person(String s)
    {
        strPlayerName = s;
    }
    
    //default constructor for player name
    Person()
    {
        strPlayerName = "unknown";
    }

}