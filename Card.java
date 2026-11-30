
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
        
        tempCard = (byte)(Math.random()*14);
        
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