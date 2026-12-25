package ZARRAY2D;
import java.util.Scanner;
public class Q3_MatrixTranspose{
    public static void printTranspose(int[][] t) {
        int trans [] [] = new int[t[0].length][t.length];
        for(int j = 0; j < t[0].length; j++) {
            for(int i = 0; i < t.length; i++) {
                trans[j][i] = t[i][j];
                if(i > 0) {
                    System.out.print(" ");
                }
                System.out.print(trans[j][i]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows: ");
        int r = sc.nextInt();
        System.out.print("Enter columns: ");
        int c = sc.nextInt();
        int [][] t = new int [r][c];
        System.out.println("Enter matrix: ");
        for(int i = 0; i < r; i++) {
            for(int j = 0; j < c; j++){

                t[i][j] = sc.nextInt();
            }
        }
        printTranspose(t);
    }
}
