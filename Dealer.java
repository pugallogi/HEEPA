
/**
 * Description: Dealer class extends person, this class represents the dealer in a game of black jack.
 * This class will keep track of the dealer's cards and calculate their point value.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
//import arraylist
import java.util.ArrayList;
public class Dealer extends Person
{
    //declare instance variables for Dealer class
    String strName;
    
    public static String strDefaultName = "Dealer";
    
    //keeps track of dealers card to only reveal their second card
    static byte bytCount;
    
    // Constructor
    Dealer(String name) 
    {
        super(name);
    }

    // Default Constructor
    Dealer() 
    {
        super(strDefaultName);
    }
    
    //Deal Card Method 
    //Draws and adds one card to dealer's hand and returns point value
    //public byte dealCard()
    //{
        //create new card object
        //Card newCard = new Card();
        
        //add card to Dealer's ArraList
        //cards.add(newCard);
        
        //return the card's value as a byte
        //return newCard.getBytCard();
    //}
    
    
    // Getter method - returns card in array list
    public ArrayList<Byte> getCards() {
        return cards;
    }
    
    // clearCards - clears all of the card in dealer's hand
    //public void clearCards() {
        //cards.clear();
    //}
    
    // Calculates the total points in the dealer's hand (Aces count as 11 or 1)
    @Override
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
    
    //method to return a card in a byte
    @Override
    public byte card()
    {
        //temparory variable to hold the score of the card
        byte tempCard;
        
        //generate a number and set tempCard to that value
        tempCard = (byte)(Math.random()*13+1);
        
        //add to the card count
        bytCount+=1;
        
        if(bytCount>=2)
        {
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