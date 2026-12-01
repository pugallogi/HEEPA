
/**
 * Write a description of class Gambler here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Gambler extends Person
{
    short shrMoney=500;
    Gambler(String s, short m)
    {
        super(s);
        this.shrMoney=m;
    }
    
    public byte dealCard()
    {
        Card.Card();
    }
    
    public double playGame()
    {
        
    }
}