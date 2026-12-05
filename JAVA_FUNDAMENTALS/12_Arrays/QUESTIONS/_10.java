package ZARRAY;
import java.util.Scanner;
public class _10 {
    public static void main (String [] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter size: ");
        int n = sc.nextInt();
        int[]arr = new int [n];
        System.out.print("enter elements: ");
        for(int i = 0; i < arr.length;i++) {
            arr[i] = sc.nextInt();

        }
    }
}
