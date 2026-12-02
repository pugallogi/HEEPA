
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

    ArrayList<Byte> cards;

    
    //constructor for player name
    Person(String s)
    {
        this.strPlayerName = s;
        this.cards = new ArrayList<Byte>();
    }
    
    //default constructor for player name
    Person()
    {
        this.strPlayerName = "unknown";
        this.cards = new ArrayList<Byte>();
    }
    
    //method to return a card in a byte
    public byte card()
    {
        //temparory variable to hold the score of the card
        byte tempCard;
        
        //generate a number and set tempCard to that value
        tempCard = (byte)(Math.random()*13+1);
        
        //with an if statement state the card the was drawn
        if(tempCard==1)
        {
            System.out.println("It's an ace");
        }
        else if(tempCard==11)
        {
            System.out.println("It's a jack");
        }
        else if(tempCard==12)
        {
            System.out.println("It's a queen");
        }
        else if(tempCard==13)
        {
            System.out.println("It's a king");
        }
        else
        {
            System.out.println("It's a "+tempCard);
        }
        
        //set anything above 10 to 10
        if(tempCard>10)
        {
            tempCard=10;
        }
        
        //sets the instance variable equal to the tempCard
        return tempCard;
    }

}