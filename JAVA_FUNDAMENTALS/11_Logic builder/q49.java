package CLAUDE_50;

import java.util.Scanner;

public class q49 {
    public static void printPythagoreanTriples(int n) {
        int count = 0;

        for (int a = 1; a <= n; a++) {
            for (int b = a + 1; b <= n; b++) {
                long sumSq = (long) a * a + (long) b * b;
                for (int c = b + 1; c <= n; c++) {
                    long cSq = (long) c * c;
                    if (cSq == sumSq) {
                        System.out.println(a + " " + b + " " + c);
                        count++;
                        break;
                    } else if (cSq > sumSq) {
                        break;
                    }
                }
            }
        }
        System.out.println("Count = " + count);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        printPythagoreanTriples(n);
    }
}