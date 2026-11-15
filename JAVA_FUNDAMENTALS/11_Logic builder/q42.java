package CLAUDE_50;

import java.util.Scanner;

public class q42 {
    public static long gcd(long a, long b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            long rem = a % b;
            a = b;
            b = rem;
        }
        return a;
    }

    public static long lcm(long a, long b) {
        if (a == 0 || b == 0) return 0;
        a = Math.abs(a);
        b = Math.abs(b);
        // Divide before multiplying to avoid overflow
        return (a / gcd(a, b)) * b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 1st number: ");
        long a = sc.nextLong();
        System.out.print("Enter 2nd number: ");
        long b = sc.nextLong();

        System.out.println("LCM = " + lcm(a, b));
    }
}