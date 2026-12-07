
import java.util.Scanner;

class Rank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid number of students");
            sc.close();
            return;
        }

        int[] marks = new int[n];
        int[] rank = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter marks of student " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            rank[i] = 1;

            for (int j = 0; j < n; j++) {
                if (marks[j] > marks[i]) {
                    rank[i]++;
                }
            }
        }

        System.out.println("\nStudent Rankings:");

        for (int i = 0; i < n; i++) {
            System.out.println("Student " + (i + 1) +
                " Marks: " + marks[i] +
                " Rank: " + rank[i]);
        }

        System.out.println("\nTop Three Students:");

        for (int r = 1; r <= 3 && r <= n; r++) {
            for (int i = 0; i < n; i++) {
                if (rank[i] == r) {
                    System.out.println("Student " + (i + 1) +
                        " Marks: " + marks[i] +
                        " Rank: " + rank[i]);
                }
            }
        }

        sc.close();
    }
}
