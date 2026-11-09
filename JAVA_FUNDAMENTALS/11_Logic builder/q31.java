package CLAUDE_50;
import java.util.Scanner;

public class q31 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        int num = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                if (j == i) {
                    System.out.print(num);
                } else {
                    System.out.print(num + " ");
                }
                num++;
            }
            System.out.println();
        }
    }
}