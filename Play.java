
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
                        
                        //while loop - runs as long as gambler chooses to hit
                        while(bolLoop==true)
                        {
                            //populates String variable with user input
                            strUserInput=new Scanner(System.in).next();
                            
                            //if statement - checks if user enters hit or stand
                            if("hit".equalsIgnoreCase(strUserInput))
                            {
                                //draws a card for gambler and recalulate's the gambler's total
                                G1.cards.add(G1.card());
                                G1.bytTotal = G1.getHandTotal();
                                
                                //if statement - checks if the gambler has been deallt five cards without busting
                                if(G1.cards.size()==5)
                                {
                                    strUserInput="";
                                } 
                                //set bolLoop to false to end the gambler's turn
                                bolLoop=false;
                            }
                            //else if statement - checks if gambler chooses to stand
                            else if("stand".equalsIgnoreCase(strUserInput))
                            {
                                //set bolLoop to false to end the gambler's turn
                                bolLoop=false;
                            }
                            else
                            {
                                //set bolLoop to true so tha the while loop repeats and prompts the user to hit or stand
                                bolLoop=true;
                                System.out.println("Please type either hit or stand");
                            }
                        }
                        //if statement - checks if gambler has gone over 21 cards
                        if(G1.bytTotal > 21)
                        {
                            //Clear user input and set bolLoop to false to gambler's turn
                            strUserInput="";
                            bolLoop=false;
                        }
                        //if statement - check if the gambler choses to hit
                        if(strUserInput.equalsIgnoreCase("hit"))
                        {
                            //set bolLoop to true to start the gambler's new turn
                            bolLoop=true;
                        }
                    }
                    
                    //set bolLoop to true
                    bolLoop=true;
                    //if statement - checks if the gambler's hand has gone over 21 cards (busted)
                    if(G1.bytTotal >21)
                    {
                        //Print that the user has busted
                        System.out.println("You busted. You lost");
                        
                        //subtract the gambler's bet from their total amount of tokens
                        G1.shrTokens -= G1.shrBet;
                        //Incrtements the player's totlal loss by 1
                        G1.bytLoss +=1;
                        //adds one loss the the gsmbler's ArrayList
                        G1.GameWL.add("Loss");
                    }
                    //else statment - runs if the player has not busted
                    else
                    {
                        // Reveals the dealers first two cards 
                        System.out.println("\nDealer's cards: ");
                        System.out.println(D1.cards.get(0)+"\n"+D1.cards.get(1));
                        
                        //while loop - dealer draws until total reaches 17 cards
                        while(D1.bytTotal<17)
                        {
                            //draws a new card, adds too the dealer's hand, recalculates the dealers score, and print new total
                            D1.cards.add(D1.card());
                            D1.bytTotal = D1.getHandTotal();
                            System.out.println("The dealer has "+D1.bytTotal+"\n");
                        }
                        
                        //if statement - checks the dealer's hand has gone over 21 cards (busted)
                        if(D1.bytTotal>21)
                        {
                            //print that the dealer has busted, pays the user'ss bet, and adss one win tho the gambler's ArrayList
                            System.out.println("Dealer busted. You win");
                            G1.shrTokens += G1.shrBet;
                            G1.bytWin +=1;
                            G1.GameWL.add("Win");
                        }
                        //else if statement - checks if the player reached 5 cards without busting
                        else if(G1.cards.size()==5)
                        {
                            //print that the user has won , pay's the user's bet, adds one win to the gambler's ArrayList
                            System.out.println("You got five cards. You win");
                            G1.shrTokens += G1.shrBet;
                            G1.bytWin +=1;
                            G1.GameWL.add("Win");
                        }
                        //else if statement - checks if the dealer's score is higher than the gambler's score
                        else if(D1.bytTotal>G1.bytTotal)
                        {
                            //prints that the gambler lost, subtract the user's bet from their total, incemenets loss count and add to ArrayList
                            System.out.println("Dealer beat you. You lost");
                            G1.shrTokens -= G1.shrBet;
                            G1.bytLoss +=1;
                            G1.GameWL.add("Loss");
                        }
                        //else if statement - checks if both the gambler and dealer have 21 cards, but the gabler has black jack
                        else if (D1.bytTotal==21&&G1.bytTotal==21&&G1.cards.size()==2&&D1.cards.size()>2)
                        {
                            
                            System.out.println("Blackjack. You win");
                            G1.shrTokens += G1.shrBet;
                            G1.bytWin +=1;
                            G1.GameWL.add("Win");
                        }//checks if the both have 21 cards but dealer has natural blackjack
                        else if (D1.bytTotal==21&&G1.bytTotal==21&&G1.cards.size()>2&&D1.cards.size()==2)
                        {
                            //prints that the user has a blackjack
                            System.out.println("Dealer had blackjack. You lose");
                            G1.shrTokens -= G1.shrBet;
                            G1.bytLoss +=1;
                            G1.GameWL.add("Loss");
                        }//check if both have natural blackjack
                        else if (D1.bytTotal==21&&G1.bytTotal==21&&D1.cards.size()==2&&G1.cards.size()==2)
                        {
                            System.out.println("Dealer had blackjack too. You push");
                            G1.GameWL.add("Draw");
                        }
                        //checks if both have same score
                        else if (D1.bytTotal==G1.bytTotal)
                        {
                            System.out.println("Same score. It's a push");
                            G1.GameWL.add("Draw");
                        }
                        //check if gambler has higher score than dealer
                        else
                        {
                            System.out.println("You beat the dealer. You win");
                            G1.shrTokens += G1.shrBet;
                            G1.bytWin +=1;
                            G1.GameWL.add("Win");
                        }
                    }
                }
                //clear arraylists
                G1.cards.clear();
                D1.cards.clear();
            }
        }while(bolLoop==true);
        
        
    }
}