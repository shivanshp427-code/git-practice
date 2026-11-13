package CLAUDE_50;
import java.util.Scanner;

public class q37 {
    public static int secondLargestDigit(int num) {
        num = Math.abs(num);
        if (num <= 9) {
            return -1;
        }

        int largest = -1;
        int second = -1;

        while (num > 0) {
            int d = num % 10;
            if (d > largest) {
                second = largest;
                largest = d;
            } else if (d < largest && d > second) {
                second = d;
            }
            num /= 10;
        }
        return second;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        System.out.println("Second largest = " + secondLargestDigit(num));
    }
}