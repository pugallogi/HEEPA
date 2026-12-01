/**
 * Write a description of class test here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class TestClass
{
    public static void main(String[] args){
    
        
        Card c1 = new Card(Card.DealCard());
        Card c2 = new Card(Card.DealCard());
    
        System.out.println(c1+"\n"+c2);

        Card c1 = new Card();
        
        Card c2 = new Card();

        

    }
}