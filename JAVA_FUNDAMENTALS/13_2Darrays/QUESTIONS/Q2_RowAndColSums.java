package ZARRAY2D;
import java.util.Scanner;
public class Q2_RowAndColSums {
public static void rowAndColSums(int[][] sum) {
    System.out.print("Row sums: ");
    for(int i = 0; i < sum.length; i++) {
        int rowSum = 0;
        for(int j = 0; j < sum[0].length; j++) {
            rowSum = rowSum + sum[i][j];
        }
            if(i > 0) {
                System.out.print(" ");
            }
        System.out.print(rowSum);
    }
        System.out.println();
    System.out.print("Column sums: ");
    for(int j = 0; j < sum[0].length; j++) {
        int colSum = 0;
        for (int i = 0; i < sum.length; i++) {
            colSum = colSum + sum[i][j];
        }
        if (j > 0) {
            System.out.print(" ");
        }

        System.out.print(colSum);
    }
    System.out.println();
}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows: ");
        int r = sc.nextInt();
        System.out.print("Enter columns: ");
        int c = sc.nextInt();
        int [][] sum = new int [r][c];
        System.out.println("Enter matrix: ");
        for(int i = 0; i < r; i++) {
            for(int j = 0; j < c; j++){

                sum[i][j] = sc.nextInt();
            }
        }
          rowAndColSums(sum);
    }
}
