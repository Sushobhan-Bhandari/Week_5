import java.util.Scanner;

/**
 * Write a description of class FixedDepositNIB here.
 *
 * @author Sushov
 * @version v1.0
 */
public class FixedDepositNIB
{
    public static void main(String[] args)
    {
        Scanner scan = new Scanner(System.in);

        float feeRate = 0.005f;
        boolean moreFD = true;


        while (moreFD) {

            System.out.print("Enter deposit amount (min 1000): ");
            float P = scan.nextFloat();

            if (P < 1000) {
                System.out.println("Deposit too low. Try again.");
                continue;
            }

            System.out.print("Enter annual interest rate (8% - 12%): ");
            float annualRate = scan.nextFloat();

            if (annualRate < 8 || annualRate > 12) {
                System.out.println("Invalid rate. Try again.");
                continue;
            }

            System.out.print("Enter duration in years (max 5): ");
            int years = scan.nextInt();
            scan.nextLine();

            if (years <= 0 || years > 5) {
                System.out.println("Invalid duration. Try again.");
                continue;
            }

            float monthlyRate = (annualRate / 12)/100;
            int months = years * 12;

            float amount = P;
            for (int i = 1; i <= months; i++) 
            {
                amount = amount + (amount * monthlyRate);
            }

            float fee = amount * feeRate; //processing fee

            float finalAmount = amount - fee;

            System.out.println("Your Final Amount: " + finalAmount);

            System.out.println("Do you want to calculate another FD? (yes/no): ");
            String choice = scan.nextLine();

            if (!choice.equals("yes")) {
                moreFD = false;
            }

            System.out.println();
        }
    }
}