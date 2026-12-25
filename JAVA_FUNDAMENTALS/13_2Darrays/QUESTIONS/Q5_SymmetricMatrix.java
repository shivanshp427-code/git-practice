package ZARRAY2D;
import java.util.Scanner;
public class Q5_SymmetricMatrix {
    public static boolean isSymmetric(int[][] s) {
        boolean isSymmetric = true;

        for (int i = 0; i < s.length; i++) {
            for (int j = 0; j < s[0].length; j++) {

                if (s[i][j] != s[j][i]) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");

        int n = sc.nextInt();
        int[][] s = new int[n][n];

        System.out.print("Enter matrix: ");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                s[i][j] = sc.nextInt();
            }
        }
        if (isSymmetric(s)) {
            System.out.println("Symmetric");
        }
        else {
            System.out.println("Not symmetric");
        }
    }
}

