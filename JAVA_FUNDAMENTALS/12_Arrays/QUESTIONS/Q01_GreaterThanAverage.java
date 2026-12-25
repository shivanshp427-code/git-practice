package ZARRAY;
import java.util.Scanner;
public class Q01_GreaterThanAverage {
    public static int BigOfAverage(int n []) {
        int sum  = 0;
        double avg;
        for(int i = 0; i < n.length; i++) {
            sum = sum + n[i];
        }
        avg = (double) sum / n.length;
        int count = 0;
        for(int i = 0; i < n.length; i++) {
            if(n[i] > avg) {
                count = count + 1;
            }

        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size: ");
        int n = sc.nextInt();
        System.out.print("Enter elements: ");
       int k [] = new int [n];
        for(int i = 0; i < n; i++) {
            k[i] = sc.nextInt();
        }
        System.out.println("Count= " + BigOfAverage(k));

    }
}
