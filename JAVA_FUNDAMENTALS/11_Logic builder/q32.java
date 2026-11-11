package CLAUDE_50;
import java.util.Scanner;

public class q32 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            int val = 1;
            for (int j = 0; j <= i; j++) {
                if (j == i) {
                    System.out.print(val);
                } else {
                    System.out.print(val + " ");
                }
                val = val * (i - j) / (j + 1);
            }
            System.out.println();
        }
    }
}