
import java.util.Scanner;

class VehicleInsurance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Car");
        System.out.println("2. Bike");
        System.out.println("3. Other");

        System.out.print("Select vehicle type: ");
        int type = sc.nextInt();

        System.out.print("Enter vehicle age: ");
        int age = sc.nextInt();

        System.out.print("Enter engine capacity (CC): ");
        int cc = sc.nextInt();

        double premium;

        switch (type) {
            case 1:
                premium = 5000;
                break;
            case 2:
                premium = 2000;
                break;
            case 3:
                premium = 7000;
                break;
            default:
                System.out.println("Invalid vehicle type");
                sc.close();
                return;
        }

        if (age < 0 || cc <= 0) {
            System.out.println("Invalid vehicle details");
        } else {
            if (age > 5) {
                premium += premium * 0.20;
            }

            if (cc > 1500) {
                premium += premium * 0.15;
            }

            System.out.println("Insurance Premium: " + premium);
        }

        sc.close();
    }
}
