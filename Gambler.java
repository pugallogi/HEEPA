
/**
 * Write a description of class Gambler here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.*;

public class Gambler extends Person
{
    static byte shrGamesPlayed;
    ArrayList<String> GameWL = new <String>ArrayList();
    short shrBet;
    static byte bytWin;
    static byte bytLoss;short shrMoney;


    Gambler(String s)
    {
        super(s);
        this.shrMoney=500;
    }
    
    //Private method that takes GameWL for outputing Win/Loss ratio to the screen
    //k
    public short bet()
    {
        boolean bolE = true;
        do
        {
            try
            {
                System.out.println("How much do you want to bet?");
                shrBet=new Scanner(System.in).nextShort();
                if(shrBet >= shrMoney)
                {
                    bolE = false;
                    
                }
                else if (shrBet < 0)
                {
                    System.out.println("ERROR PLEASE ENTER A NUMBER FROM GREATER THEN 0");
                    bolE = true;
                }
            }catch(Exception e)
            {
                System.out.println("ERROR PLEASE ENTER A NUMBER FROM 1-32000");
                bolE = true;
            }
        }while(bolE);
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
}
