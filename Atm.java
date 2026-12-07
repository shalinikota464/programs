
import java.util.Scanner;

public class Atm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double minimumBalance = 1000;

        System.out.print("Enter account balance: ");
        double balance = sc.nextDouble();

        System.out.print("Enter withdrawal amount: ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        }
        else if (balance - amount < minimumBalance) {
            System.out.println("Minimum balance must be maintained");
        }
        else if (amount > balance) {
            System.out.println("Insufficient balance");
        }
        else {
            balance = balance - amount;

            System.out.println("Withdrawal successful");
            System.out.println("Remaining Balance: " + balance);
        }

        sc.close();
    }
}