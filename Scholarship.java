
import java.util.Scanner;

class Scholarship {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks percentage: ");
        double marks = sc.nextDouble();

        System.out.print("Enter attendance percentage: ");
        double attendance = sc.nextDouble();

        System.out.print("Enter family income: ");
        double income = sc.nextDouble();

        if (marks >= 85 && attendance >= 75 &&
            income < 250000) {
            System.out.println("Eligible for Scholarship");
        } else {
            System.out.println("Not Eligible for Scholarship");
        }

        sc.close();
    }
}
