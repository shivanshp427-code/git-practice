package ZARRAY;
import java.util.Scanner;
public class Q03_CheckSorted {
    public static void checkSorted(int[] n) {
        boolean isAsc = true;
        boolean isDesc = true;
        for (int i = 0; i < n.length - 1; i++) {
            if (n[i] < n[i + 1]) {
                isDesc = false;
            } else if (n[i] > n[i + 1]) {
                isAsc = false;
            }
        }
        if (isAsc == true) {
            System.out.println("Sorted ascending");
        } else if (isDesc == true) {
            System.out.println("Sorted descending");
        } else {
            System.out.println("Not sorted");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size: ");
        int n = sc.nextInt();
        System.out.print("Enter elements: ");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        checkSorted(arr);
    }
}
