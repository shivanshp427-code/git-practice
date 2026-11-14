package CLAUDE_50;
import java.util.Scanner;

public class q39 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        String[] words = {"Zero", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine"};

        if (num == 0) {
            System.out.println("Zero");
            return;
        }

        num = Math.abs(num);
        int temp = num;
        int div = 1;
        while (temp >= 10) {
            div *= 10;
            temp /= 10;
        }

        boolean first = true;
        while (div > 0) {
            int digit = num / div;
            if (!first) {
                System.out.print(" ");
            }
            System.out.print(words[digit]);
            first = false;
            num %= div;
            div /= 10;
        }
        System.out.println();
    }
}