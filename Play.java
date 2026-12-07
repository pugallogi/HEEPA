
/**
 * Description: This class should run the game when called using 
 * the method in other classes to deal cards and ask
 * questions, and should calculate the winner of each hand 
 * and modify the variables based on who won
 *
 * @author (Eryk Mooder)
 * @version (11/30/2026)
 */
//importing scanner 
import java.util.Scanner;
public class Play
{
    public static void play()
    {
        //declare a variable of type string to hold user input
        String strUserInput;
        
        //declare a variable of type boolean for loops
        boolean bolLoop=true;
        
        //create a dealer object with the name donna
        Dealer D1 = new Dealer("Donna");
        
        //prompt user to enter their name
        System.out.println("Hello there what is your name?");
        
        //populating strUserInput with users response
        strUserInput = new Scanner(System.in).nextLine();
        
        //creates a gambler object with user input
        Gambler G1 = new Gambler(strUserInput);
        
        //adds an element to the arraylist to check if they leave before they play any hands
        G1.GameWL.add("NOGAMES");
        
        //outputting welcome screen
        System.out.println("Welcome to HEEPA BlackJack " + G1.strPlayerName);
        
        //output how much they have to play with
        System.out.println("You have 500 to play with courtesy of us");
        
        //do while that loop the entire game as long as bolLoop is true
        do
        {
            //checks if tokens is 0 and sets bolLoop to false to make them leave the game
            if(G1.shrTokens==0)
            {
                bolLoop=false;
                System.out.println("You were kicked out because your broke");
            }
            else
            {
                //outputs current tokens they have
                System.out.println("Current Tokens: "+G1.getMoney());
                
                //gets their bet and outputs it while setting their bet in the object
                System.out.println("Bet of : "+G1.bet());
                
                //checks if user bet 0 to exit the game and tries to get them to stay
                //if they are sure it outputs that they leave, their total tokens, and their record
                if(G1.shrBet==0)
                {
                    System.out.println("You stand up to leave");
                    System.out.println("Are you sure you want to go?");
                    while(bolLoop==true)
                    {
                        strUserInput=new Scanner(System.in).next();
                        if("yes".equalsIgnoreCase(strUserInput)&&G1.GameWL.get(G1.GameWL.size()-1).equals("NOGAMES"))
                        {
                            System.out.println("You got to play at least one game right!");
                            System.out.println("Are you sure?");
                            while(bolLoop==true)
                            {
                                strUserInput=new Scanner(System.in).next();
                                
                                if("yes".equalsIgnoreCase(strUserInput))
                                {
                                    System.out.println("Ok. You leave HEEPA BlackJack");
                                    System.out.println("You left with "+G1.shrTokens+" tokens.");
                                    System.out.println("You had a record of: \nWins: "+G1.bytWin+"  Losses: "+G1.bytLoss);
                                    bolLoop=false;
                                }
                                else if("no".equalsIgnoreCase(strUserInput))
                                {
                                    System.out.println("You sit down");
                                    bolLoop=false;
                                }
                                else
                                {
                                    bolLoop=true;
                                    System.out.println("Please type either yes or no");
                                }
                            }
                        }
                        else if("yes".equalsIgnoreCase(strUserInput)&&G1.GameWL.get(G1.GameWL.size()-1).equals("Loss"))
                        {
                            System.out.println("You can't end on a loss!");
                            System.out.println("Are you sure?");
                            while(bolLoop==true)
                            {
                                strUserInput=new Scanner(System.in).next();
                                
                                if("yes".equalsIgnoreCase(strUserInput))
                                {
                                    System.out.println("Ok. You leave HEEPA BlackJack");
                                    System.out.println("You left with "+G1.shrTokens+" tokens.");
                                    System.out.println("You had a record of: \nWins: "+G1.bytWin+"  Losses: "+G1.bytLoss);
                                    bolLoop=false;
                                }
                                else if("no".equalsIgnoreCase(strUserInput))
                                {
                                    System.out.println("You sit down");
                                    bolLoop=false;
                                }
                                else
                                {
                                    bolLoop=true;
                                    System.out.println("Please type either yes or no");
                                }
                            }
                        }
                        else if("yes".equalsIgnoreCase(strUserInput)&&G1.GameWL.get(G1.GameWL.size()-1).equals("Win"))
                        {
                            System.out.println("You're on a hot streak!");
                            System.out.println("Are you sure?");
                            while(bolLoop==true)
                            {
                                strUserInput=new Scanner(System.in).next();
                                
                                if("yes".equalsIgnoreCase(strUserInput))
                                {
                                    System.out.println("Ok. You leave HEEPA BlackJack");
                                    System.out.println("You left with "+G1.shrTokens+" tokens.");
                                    System.out.println("You had a record of: \nWins: "+G1.bytWin+"  Losses: "+G1.bytLoss);
                                    bolLoop=false;
                                }
                                else if("no".equalsIgnoreCase(strUserInput))
                                {
                                    System.out.println("You sit down");
                                    bolLoop=false;
                                }
                                else
                                {
                                    bolLoop=true;
                                    System.out.println("Please type either yes or no");
                                }
                            }
                        }
                        else if("no".equalsIgnoreCase(strUserInput))
                        {
                            System.out.println("You sit down");
                            bolLoop=false;
                        }
                        else
                        {
                            bolLoop=true;
                            System.out.println("Please type either yes or no");
                        }
                    }
                    if("no".equalsIgnoreCase(strUserInput))
                    {
                        bolLoop=true;
                    }
                }
                //if bet is valid and above 0 than plays a hand
                else
                {
                    //initializes card count to 0
                    D1.bytCount = 0;
                    
                    //generates and prints card value and adds to the gambler ArrayList
                    System.out.println("Your cards");
                    G1.cards.add(G1.card());
                    
                    //dealer card
                    //deals the dealer's first hidden card and adds the the dealer's ArrayList
                    D1.cards.add(D1.card());
                    
                    //deals the gambler's second card and adds it to the gambler's hand
                    G1.cards.add(G1.card());
                    
                    //prints the dealer's first visible card
                    System.out.println("");
                    System.out.println("Dealer's top card");
                    
                    //Deals the dealer's second card and adds it to the dealers hand
                    D1.cards.add(D1.card());
                    
                    //calculates the dealer's current card value and sets it as the dealer's bytTotal value
                    D1.bytTotal = D1.getHandTotal();
                    
                    //initalize boolean bolLoop as true
                    bolLoop=true;
                    //while loop, runs as long as bool loop is true
                    while(bolLoop==true)
                    {
                        //calculate the player's current score
                        G1.bytTotal = G1.getHandTotal();
                        
                        //print the gambler's current score
                        System.out.println("Your total is "+G1.bytTotal);
                        
                        ////print the dealer's second card at index 1, keeping index 0 hidden
                        System.out.println("The dealer has "+D1.cards.get(1));
                        
                        //prompts user to either hit or stand
                        System.out.println("Would you like to hit or stand. (Please type either hit or stand)");
                        
                        //while loop - runs as long as gambler chooses t
                        while(bolLoop==true)
                        {
                            strUserInput=new Scanner(System.in).next();
                            if("hit".equalsIgnoreCase(strUserInput))
                            {
                                G1.cards.add(G1.card());
                                G1.bytTotal = G1.getHandTotal();
                                if(G1.cards.size()==5)
                                {
                                    strUserInput="";
                                } 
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
                        if(G1.bytTotal > 21)
                        {
                            strUserInput="";
                            bolLoop=false;
                        }
                        if(strUserInput.equalsIgnoreCase("hit"))
                        {
                            bolLoop=true;
                        }
                    }
                    bolLoop=true;
                    if(G1.bytTotal >21)
                    {
                        System.out.println("You busted. You lost");
                        G1.shrTokens -= G1.shrBet;
                        G1.bytLoss +=1;
                        G1.GameWL.add("Loss");
                    }
                    else
                    {
                        System.out.println("\nDealer's cards: ");
                        System.out.println(D1.cards.get(0)+"\n"+D1.cards.get(1));
                        
                        while(D1.bytTotal<17)
                        {
                            D1.cards.add(D1.card());
                            D1.bytTotal = D1.getHandTotal();
                            System.out.println("The dealer has "+D1.bytTotal+"\n");
                        }
                        
                        if(D1.bytTotal>21)
                        {
                            System.out.println("Dealer busted. You win");
                            G1.shrTokens += G1.shrBet;
                            G1.bytWin +=1;
                            G1.GameWL.add("Win");
                        }
                        else if(G1.cards.size()==5)
                        {
                            System.out.println("You got five cards. You win");
                            G1.shrTokens += G1.shrBet;
                            G1.bytWin +=1;
                            G1.GameWL.add("Win");
                        }
                        else if(D1.bytTotal>G1.bytTotal)
                        {
                            System.out.println("Dealer beat you. You lost");
                            G1.shrTokens -= G1.shrBet;
                            G1.bytLoss +=1;
                            G1.GameWL.add("Loss");
                        }
                        else if (D1.bytTotal==21&&G1.bytTotal==21&&G1.cards.size()==2&&D1.cards.size()>2)
                        {
                            System.out.println("Blackjack. You win");
                            G1.shrTokens += G1.shrBet;
                            G1.bytWin +=1;
                            G1.GameWL.add("Win");
                        }
                        else if (D1.bytTotal==21&&G1.bytTotal==21&&G1.cards.size()>2&&D1.cards.size()==2)
                        {
                            System.out.println("Dealer had blackjack. You lose");
                            G1.shrTokens -= G1.shrBet;
                            G1.bytLoss +=1;
                            G1.GameWL.add("Loss");
                        }
                        else if (D1.bytTotal==21&&G1.bytTotal==21&&D1.cards.size()==2&&G1.cards.size()==2)
                        {
                            System.out.println("Dealer had blackjack too. You push");
                            G1.GameWL.add("Draw");
                        }
                        else if (D1.bytTotal==G1.bytTotal)
                        {
                            System.out.println("Same score. It's a push");
                            G1.GameWL.add("Draw");
                        }
                        else
                        {
                            System.out.println("You beat the dealer. You win");
                            G1.shrTokens += G1.shrBet;
                            G1.bytWin +=1;
                            G1.GameWL.add("Win");
                        }
                    }
                    
                    System.out.print('\u000C');
                }
                G1.cards.clear();
                D1.cards.clear();
            }
        }while(bolLoop==true);
        
        
    }
}