package CLAUDE_50;
import java.util.Scanner;

public class q33 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            int maxCol = Math.max(i, n - i + 1);
            for (int j = 1; j <= maxCol; j++) {
                if (j == i || j == n - i + 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}