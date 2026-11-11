package CLAUDE_50;
import java.util.Scanner;

public class q34 {
    public static long toBinary(int n) {
        if (n == 0) {
            return 0;
        }
        long binary = 0;
        long place = 1;
        while (n > 0) {
            int rem = n % 2;
            binary = binary + rem * place;
            place *= 10;
            n /= 2;
        }
        return binary;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        System.out.println("Binary = " + toBinary(n));
    }
}