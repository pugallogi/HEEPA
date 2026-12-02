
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
<<<<<<< HEAD
    ArrayList<Card> cards = new ArrayList<Card>();
=======
    ArrayList<Card> cards;
>>>>>>> 229e5c7e20ba7ffe4e5792d6d503f5163d4b1c6a
    
    //constructor for player name
    Person(String s)
    {
        this.strPlayerName = s;
        this.cards = new ArrayList<Card>();
    }
    
    //default constructor for player name
    Person()
    {
        this.strPlayerName = "unknown";
        this.cards = new ArrayList<Card>();
    }

}