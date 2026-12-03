/**
 * Write a description of class test here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class TestClass
{
    public static void main(String[] args)
    {
        Dealer d1 = new Dealer("test");
        
        //doesn't go into cards arraylist
        d1.cards.add(d1.card());
        d1.cards.add(d1.card());
        
        System.out.println(d1.getHandTotal());
    }
}