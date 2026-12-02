
/**
 * Write a description of class Gambler here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.ArrayList;
import java.util.List;
public class Gambler extends Person
{
    static byte shrGamesPlayed;
    ArrayList<String> GameWL = new <String>ArrayList();
    short shrBet;
    static byte bytWin;
    static byte bytLoss;
    
    Gambler(String s)
    {
        super(s);
    }

    short shrMoney=500;
    Gambler(String s, short m)
    {
        super(s);
        this.shrMoney=m;
    }
    
    //Private method that takes GameWL for outputing Win/Loss ratio to the screen

}
