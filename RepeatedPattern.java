
import java.util.Scanner;

class RepeatedPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Enter a positive number");
        } else {
            String s = String.valueOf(n);

            for (int i = 0; i < s.length(); i++) {
                for (int j = 0; j <= i; j++) {
                    System.out.print(s.charAt(i));
                }

                System.out.print(" ");
            }
        }

        sc.close();
    }
}
