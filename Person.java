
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
    
    byte bytTotal;
    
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
    
    // Calculates the total points in the dealer's hand (Aces count as 11 or 1)
    public byte getHandTotal() 
    {
        // declare a variabels of type byte to keep track of the dealer's running point total
        //and two keep trach of the number of aces
        byte bytTotal = 0;
        byte bytAces = 0;
        
        //for loop - loops through each card in the arraylist

        for (byte i = 0; i < this.cards.size(); i++) 
        {
            // select card at index 1
            byte currentCard = this.cards.get(i);
            
            // Checks if the card is an Ace, checks if card value is equal to 1
            if (currentCard == 1) 
            {
                // Counts ace as a byte value of 1 in hand
                bytAces += (byte) (1);
                // Adds 11 points to the total (the best value for an Ace)
                bytTotal += (byte) (11);
            } 
            else 
            {
                // For any other cards adds normal value
                bytTotal += currentCard;
            }
        }
        
        // while loop - keeps deales from losing when they have an ace.
        while (bytTotal > 21 && bytAces > 0) {
            // Subtracts 10 points so the Ace changes from worth 11 to worth 1
            bytTotal -= (byte) (10);
            // Reduces the count of Aces still valued at 11
            bytAces -= (byte) (1);
        }
        
        // Returns the final calculated hand total as a byte
        return bytTotal;
    }
}