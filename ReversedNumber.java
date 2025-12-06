import java.util.Scanner;

/**
 * Write a description of class ReversedNumber here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ReversedNumber
{
    public static void main(String[] args)
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("enter a positive integer: ");
        int num = scan.nextInt();
        
        int i = 0;
        int r = 0;
        while (num != 0)
        {
            r = num % 10;
            i = (i * 10) + r;
            num = num / 10;
        }
        System.out.println(i);
    }
}