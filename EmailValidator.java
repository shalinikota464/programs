
import java.util.Scanner;

class EmailValidator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        int at = email.indexOf('@');
        int lastDot = email.lastIndexOf('.');

        if (at > 0 &&
            at == email.lastIndexOf('@') &&
            lastDot > at + 1 &&
            lastDot < email.length() - 1 &&
            !email.contains(" ")) {

            System.out.println("Valid Email");
        } else {
            System.out.println("Invalid Email");
        }

        sc.close();
    }
}
