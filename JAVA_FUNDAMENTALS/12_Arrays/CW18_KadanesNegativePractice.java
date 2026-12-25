package TOPIC_10;
import java.util.Scanner;
public class CW18_KadanesNegativePractice {
    public static void kadanes(int numbers[]) {
        int maximumSum = Integer.MIN_VALUE;
        int currentSum = 0;

        for(int i = 0; i < numbers.length; i++) {
            currentSum += numbers[i];
            maximumSum = Math.max(currentSum, maximumSum);
            if(currentSum < 0) {
                currentSum = 0;
            }

        }
        System.out.println("max sub array sum is : " + maximumSum);
    }

    static void main(String[] args) {
        int numbers[] = {-1, -2, -3, -4};
        kadanes(numbers);
    }
}


