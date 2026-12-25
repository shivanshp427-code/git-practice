package TOPIC_11;
import java.util.Scanner;
public class HW2_SecondRowSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        int nums[][] = {{1, 4, 9},
                {11, 4, 3},
                {2, 2, 3}};
            for (int j = 0; j < nums[1].length; j++) {
               sum = sum + nums[1][j];

            }
        System.out.println("Output - " + sum);
    }
}

