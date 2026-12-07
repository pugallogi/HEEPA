
/**
 * Description: This is the class that controls the player otherwise the "Gambler". 
 * The gambler starts with 500 tokens and has a bet method 
 * to ensure that all bets it can place are valid.
 * The card class generates a number between 1-13 and picks between 
 * regular cards or kings, queens, or jacks. It ensures anything above 10 
 * is set to 10 and finally the getHandTotal method that calculates the 
 * dealers hand and prevents the dealer from losing if they have an ace.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;

public class Gambler extends Person
{
    //Declare a static byte for GamesPlayed
    static byte bytGamesPlayed;
    ArrayList<String> GameWL = new <String>ArrayList();
    //Declare a short for bets
    short shrBet;
    //declare static byte for wins and losses
    static byte bytWin, bytLoss;
    //declare a static short for tokens
    static short shrTokens;
    static byte shrGamesPlayed;
    
    //constructor for gambler
    Gambler(String s)
    {
        super(s);
        this.shrTokens=500;
    }
    
    //getter to return tokens
    public short getMoney()
    {
        return this.shrTokens;
    }
    
    //Private method that takes GameWL for outputing Win/Loss ratio to the screen
    public short bet()
    {
        //Create a variable for type boolean for error-trapping
        boolean bolE = true;
        
        //do-while loop that runs when the player places a bet
        do
        {
            //try catch block to ensure player bets a valid amount
            try
            {
                System.out.println("How much do you want to bet?");
                System.out.println("To exit, please bet 0");
                shrBet=new Scanner(System.in).nextShort();
                bolE=false;
                
                //Checks if user's bet is valid
                if(shrBet > shrTokens)
                {
                    bolE = true;
                    System.out.println("ERROR PLEASE ENTER AN AMOUNT OF TOKENS YOU HAVE");
                }
                //Checks if user's bet is at least 0
                else if (shrBet < 0)
                {
                    System.out.println("ERROR PLEASE ENTER A NUMBER GREATER THAN 0");
                    bolE = true;
                }
            }catch(Exception e) //catch block is used to ensure player enters a number
            {
                System.out.println("ERROR PLEASE ENTER A NUMBER");
                bolE = true;
            }
        }while(bolE);
        //returns the bet to where it was called
        return shrBet;
    }
    
    //method to return a card in a byte
    @Override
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
}

