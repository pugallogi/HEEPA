
/**
 * Write a description of class Card here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Card
{
    byte bytCard;
    
    
    Card(byte c)
    {
        this.bytCard = c;
    }
    
    public static byte DealCard()
    {
        byte tempCard = (byte)((Math.random())*13+1);
        if(tempCard>10)
        {
            tempCard=10;
        }
        return tempCard;
    }
}