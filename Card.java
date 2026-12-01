
/**
 * Write a description of class Card here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Card
{
    //declare an instance variable to hold the card that was drawn
    byte bytCard;
    
    //constructor to intailize an object of card
    Card()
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
        this.bytCard = tempCard;
    }
    
    //toString method to output the value of the card
    public String toString()
    {
        return ""+this.bytCard;
    }
}