package ZARRAY;
import java.util.Scanner;
public class Q07_MissingNumber {
    public static int findMissingNumber(int n, int[] arr) {
        long expectedSum = (long) n * (n + 1) / 2;

        long actualSum = 0;
        for (int num : arr) {
            actualSum += num;
        }

        return (int) (expectedSum - actualSum);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        int[] arr = new int[n - 1];
        System.out.print("Enter " + (n - 1) + " numbers: ");
        for (int i = 0; i < n - 1; i++) {
            arr[i] = sc.nextInt();
        }

        int missing = findMissingNumber(n, arr);
        System.out.println("Missing = " + missing);

        sc.close();
    }
}
