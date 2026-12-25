package TOPIC_11;
import java.util.Scanner;
public class HW1_CountSevens {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int countOf7 = 0;
        int array[][] = {{4, 7, 8},
                         {8, 7, 8},
                         {7, 7, 0}};
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[0].length; j++) {
                if (array[i][j] == 7) {
                    countOf7++;
                }

            }

        }
        System.out.println("Output - " + countOf7);
    }


}
