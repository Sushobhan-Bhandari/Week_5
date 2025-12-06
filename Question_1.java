/**
 * Write a description of class Question_1 here.
 *
 * @author Sushov
 * @version v1.0
 */
public class Question_1
{
    public static void main(String[] args)
    {
        System.out.println("For loop");
        for(int i = 2; i<=20; i = i+2)
        {
            System.out.println(i);
        }
        
        System.out.println("While loop");
        int j = 2;
        while (j<=20)
        {
            System.out.println(j);
            j = j+2;
        }
        
        System.out.println("Do-while loop");
        int l = 2;
        do
        {
            System.out.println(l);
            l = l+2;
        }while(l<=20);
    }
}