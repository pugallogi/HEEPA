
/**
 * Write a description of class gamblerHussein here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class gamblerHussein
{
    short shrBet, shrMoney;
    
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
}