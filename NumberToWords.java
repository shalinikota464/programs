
import java.util.Scanner;

class NumberToWords {

    static String[] ones = {
        "Zero", "One", "Two", "Three", "Four",
        "Five", "Six", "Seven", "Eight", "Nine"
    };

    static String[] teens = {
        "Ten", "Eleven", "Twelve", "Thirteen",
        "Fourteen", "Fifteen", "Sixteen",
        "Seventeen", "Eighteen", "Nineteen"
    };

    static String[] tens = {
        "", "", "Twenty", "Thirty", "Forty",
        "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
    };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a three-digit number: ");
        int n = sc.nextInt();

        if (n < 100 || n > 999) {
            System.out.println("Enter a valid three-digit number");
        } else {
            int h = n / 100;
            int r = n % 100;

            System.out.print(ones[h] + " Hundred ");

            if (r < 10) {
                System.out.println(ones[r]);
            }
            else if (r < 20) {
                System.out.println(teens[r - 10]);
            }
            else {
                System.out.print(tens[r / 10]);

                if (r % 10 != 0) {
                    System.out.print(" " + ones[r % 10]);
                }

                System.out.println();
            }
        }

        sc.close();
    }
}
