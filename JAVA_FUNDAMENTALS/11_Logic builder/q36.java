package CLAUDE_50;
import java.util.Scanner;

public class q36 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        boolean first = true;
        for (int i = 2; i * i <= n; i++) {
            while (n % i == 0) {
                if (!first) {
                    System.out.print(" ");
                }
                System.out.print(i);
                first = false;
                n /= i;
            }
        }
        if (n > 1) {
            if (!first) {
                System.out.print(" ");
            }
            System.out.print(n);
            first = false;
        }

        if (!first) {
            System.out.println();
        }
    }
}