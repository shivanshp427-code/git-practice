package TOPIC_11;
import java.util.Scanner;
public class HW0_MaxElementInMatrix {
    public static void search(int[][] matrix, int max) {
        max = Integer.MIN_VALUE;
        int max_i = 0;
        int max_j = 0;
        for(int i = 0; i < matrix.length; i++) {
            for(int j = 0; j < matrix[0].length; j++) {
                if(matrix[i][j] > max) {
                    max = matrix[i][j];
                    max_i = i;
                    max_j = j;
                }
            }
        }
        System.out.println("Sabse bada number hai: " + max);
        System.out.println("Wo cell (" + (max_i + 1) + "," + (max_j + 1) + ") pe hai");
    }
    public static void main(String[] args) {
        int matrix [] [] = new int[3] [3];
        System.out.print("Enter elements: ");
        int n = matrix.length, m = matrix[0].length;


        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                matrix [i][j] = sc.nextInt();
            }
        }
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        search(matrix, n);
    }
}



