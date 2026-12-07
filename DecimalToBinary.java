
import java.util.Scanner;

class DecimalToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Enter a non-negative number");
        } else if (n == 0) {
            System.out.println("Binary: 0");
        } else {
            String binary = "";

            while (n > 0) {
                int remainder = n % 2;

                binary = remainder + binary;

                n = n / 2;
            }

            System.out.println("Binary: " + binary);
        }

        sc.close();
    }
}
