package ZARRAY2D;
import java.util.Scanner;
public class Q6_SkewSymmetricMatrix {
    public static boolean isSkewSymmetric(int[][] m) {
        int n = m.length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (i == j && m[i][j] != 0) {
                    return false;
                }
                if (m[i][j] != -m[j][i]) {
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

        int[][] m = new int[n][n];
        System.out.println("Enter matrix: ");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                m[i][j] = sc.nextInt();
            }
        }

        if (isSkewSymmetric(m)) {
            System.out.println("Skew-Symmetric");
        } else {
            System.out.println("Not Skew-Symmetric");
        }
    }
}
