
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
    static byte bytLoss;short shrMoney;


    Gambler(String s)
    {
        super(s);
        this.shrMoney=500;
    }
    
    //Private method that takes GameWL for outputing Win/Loss ratio to the screen
    //k

}
