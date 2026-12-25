package TOPIC_10;
import java.util.Scanner;
public class CW12_PrintPairsWithCount {
    public static void printPairs(int numbers[]) {
        int totalPairs = 0;
        for(int i = 0; i < numbers.length; i++) {
            int current = numbers[i];
            for(int j = i + 1; j < numbers.length; j++) {
                System.out.print("(" + current + "," + numbers[j] + ")");
                totalPairs++;
            }
            System.out.println();
        }
        System.out.print("Total Pairs : " + totalPairs);
    }

    public  static void main(String[] args) {
        int numbers[] = {2, 4, 6, 8, 10};
        printPairs(numbers);
    }

}

