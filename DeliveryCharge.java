
import java.util.Scanner;

class DeliveryCharge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter order amount: ");
        double amount = sc.nextDouble();

        System.out.print("Enter delivery distance: ");
        double distance = sc.nextDouble();

        System.out.print("Are you a member? (yes/no): ");
        String member = sc.next();

        double charge;

        if (amount < 0 || distance < 0) {
            System.out.println("Invalid input");
        }
        else if (amount > 1000) {
            charge = 0;
            System.out.println("Delivery Charge: " + charge);
        }
        else {
            if (member.equalsIgnoreCase("yes")) {
                charge = 20;
            } else {
                charge = 50;
            }

            if (distance > 10) {
                charge += (distance - 10) * 10;
            }

            System.out.println("Delivery Charge: " + charge);
        }

        sc.close();
    }
}
