
/**
 * Write a description of class Play here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
//importing scanner 
import java.util.Scanner;
public class Play
{
    public static void play()
    {
        String strUserInput;
        boolean bolLoop=true;
        
        Dealer D1 = new Dealer("Donna");
        
        System.out.println("Hello there what is your name?");
        
        //populating strUserInput with users response
        strUserInput = new Scanner(System.in).nextLine();
        Gambler G1 = new Gambler(strUserInput);
        
        //outputting welcome screen
        System.out.println("Welcome to HEEPA BlackJack " + G1.strPlayerName);
        
        System.out.println("You have 500 to play with courtesy of us");
        
        do
        {
            System.out.println("Current Money: "+G1.getMoney());
            
            System.out.println("Bet of : $"+G1.bet());
            if(G1.shrBet==0)
            {
                bolLoop=false;
            }
            else
            {
                G1.card();
                D1.card();
                G1.card();
                D1.card();
                
                
                while(bolLoop==true)
                {
                    G1.bytTotal = G1.getHandTotal();
                    System.out.println("You total is "+G1.bytTotal);
                    
                    System.out.println("The dealer has "+D1.cards.get(1));
                    
                    System.out.println("Would you like to hit or stand. (Please type either hit or stand)");
                    
                    while(bolLoop==true)
                    {
                        strUserInput=new Scanner(System.in).next();
                        if("hit".equalsIgnoreCase(strUserInput))
                        {
                            G1.card();
                            bolLoop=false;
                        }
                        else if("stand".equalsIgnoreCase(strUserInput))
                        {
                            bolLoop=false;
                        }
                        else
                        {
                            bolLoop=true;
                            System.out.println("Please type either hit or stand");
                        }
                    }
                    if(strUserInput.equalsIgnoreCase("hit"))
                    {
                        bolLoop=true;
                    }
                }
                
                
            }
        }while(bolLoop==true);
    }
}