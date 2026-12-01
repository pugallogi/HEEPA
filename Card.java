
/**
 * Write a description of class Card here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Card
{
    byte bytCard;
    
    Card()
    {
        byte tempCard;
        
        tempCard = (byte)(Math.random()*13+1);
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
        
        
        if(tempCard>10)
        {
            tempCard=10;
        }
        
        this.bytCard = tempCard;
    }
    
    public String toString()
    {
        return ""+this.bytCard;
    }
}