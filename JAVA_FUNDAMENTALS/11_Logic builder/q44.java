package CLAUDE_50;

import java.util.Scanner;

public class q44 {
    public static int floorSqrt(int n) {
        if (n <= 0) return 0;

        long low = 1;
        long high = n;
        int ans = 0;

        while (low <= high) {
            long mid = low + (high - low) / 2;
            long sq = mid * mid; // Trap: int mid * mid overflows at 46341 * 46341

            if (sq <= n) {
                ans = (int) mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        System.out.println("Floor sqrt = " + floorSqrt(n));
    }
}