package TOPIC_10;
import java.util.Scanner;
public class CW01_ArrayLoopBasics {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i = 0; i < n; i++) {
            int marks[] = new int[i];
            System.out.print(i + " ");
        }
    }
}
