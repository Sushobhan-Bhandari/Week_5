import java.util.Scanner;

/**
 * Write a description of class SimpleCalculator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SimpleCalculator
{
    public static void main(String[] args)
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter first number: ");
        float a = scan.nextInt();
        System.out.println("Enter second number: ");
        float b = scan.nextInt();
        
        scan.nextLine();
        
        String input = " ";
        while (!input.equals("stop"))
        {
            System.out.println("Operation: ");
            input = scan.nextLine();
            
            switch(input)
            {
                case "+" -> System.out.println("a+b=" + (a+b));
                case "-" -> System.out.println("a-b=" + (a-b));
                case "*" -> System.out.println("a*b=" + (a*b));
                case "/" -> System.out.println("a/b=" + (a/b));
                
                default -> input = "stop";
            }
        }
    }
}