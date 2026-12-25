package ZARRAY2D;
import java.util.Scanner;
public class Q1_PrintMatrix {
public static void printMatrix(int[][] matrix) {
    for(int i = 0; i < matrix.length; i++) {
        for(int j = 0; j < matrix[0].length; j++) {
            if(j > 0) {
                System.out.print(" ");
            }
            System.out.print(matrix[i][j]);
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
        int [][] matrix = new int [r][c];
        System.out.print("Enter matrix: ");
        for(int i = 0; i < r; i++) {
            for(int j = 0; j < c; j++){

                matrix[i][j] = sc.nextInt();
            }
        }
        printMatrix(matrix);
    }
}
