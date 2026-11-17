package CLAUDE_50;

import java.util.Scanner;

public class q48 {
    private static void printRow(int n, int i) {
        for (int s = 0; s < n - i; s++) {
            System.out.print(" ");
        }
        System.out.print("*");
        if (i > 1) {
            for (int s = 0; s < 2 * i - 3; s++) {
                System.out.print(" ");
            }
            System.out.print("*");
        }
        System.out.println();
    }

    public static void printHollowDiamond(int n) {
        if (n <= 0) return;

        // Upper half (1 to n)
        for (int i = 1; i <= n; i++) {
            printRow(n, i);
        }
        // Lower half (n - 1 down to 1)
        for (int i = n - 1; i >= 1; i--) {
            printRow(n, i);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        printHollowDiamond(n);
    }
}