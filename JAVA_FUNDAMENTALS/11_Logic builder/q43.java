package CLAUDE_50;

import java.util.Scanner;

public class q43 {
    public static int countPrimes(int n) {
        if (n < 2) return 0;

        boolean[] isComposite = new boolean[n + 1];
        for (int i = 2; (long) i * i <= n; i++) {
            if (!isComposite[i]) {
                for (int j = i * i; j <= n; j += i) {
                    isComposite[j] = true;
                }
            }
        }

        int count = 0;
        for (int i = 2; i <= n; i++) {
            if (!isComposite[i]) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        System.out.println("Count = " + countPrimes(n));
    }
}