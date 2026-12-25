package ZARRAY;
import java.util.Scanner;
public class Q02_CountMaxElement {
    public static void countMax(int [] n) {
        int count = 1;
        int max = n[0];
        for(int i = 1; i < n.length; i++) {
            if(n[i] > max) {
                max = n[i];
                count = 1;
            }
            else if(n[i] == max) {
                count = count + 1;
            }
        }
        System.out.println("Max = " + max);
        System.out.println("Count = " + count);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size: ");
        int n = sc.nextInt();
        System.out.print("Enter element: ");
        int s [] = new int[n];
        for(int i = 0; i < n; i++) {
            s[i] = sc.nextInt();
        }
        countMax(s);
    }
}
