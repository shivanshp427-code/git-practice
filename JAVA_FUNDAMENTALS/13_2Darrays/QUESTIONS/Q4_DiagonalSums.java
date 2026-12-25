package ZARRAY2D;
import java.util.Scanner;
public class Q4_DiagonalSums {
    public static void sumOfDiagonals(int [][] d) {
        int mainSum = 0;
        int secSum = 0;
        for(int i = 0; i < d.length; i++) {
            mainSum = mainSum + d[i][i];
            secSum = secSum + d[i][(d.length - 1) - i];
        }
        System.out.println("Main diagonal = " + mainSum);
        System.out.println("Secondary diagonal = " + secSum);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        int [][] d = new int [n][n];
        System.out.println("Enter matrix: ");
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++){

                d[i][j] = sc.nextInt();
            }
        }
        sumOfDiagonals(d);
    }
}

