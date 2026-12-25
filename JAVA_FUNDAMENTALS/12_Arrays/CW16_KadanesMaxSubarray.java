package TOPIC_10;

public class CW16_KadanesMaxSubarray {
    public static void kadanes(int numbers[]) {
        int maximumSum = Integer.MIN_VALUE;
        int currentSum = 0;

        for(int i = 0; i < numbers.length; i++) {
            currentSum += numbers[i];
            if(currentSum < 0) {
                currentSum = 0;
            }
            maximumSum = Math.max(currentSum, maximumSum);
        }
        System.out.println("max sub array sum is : " + maximumSum);
    }

    static void main(String[] args) {
        int numbers[] = {-2, -3, 4, -1, -2, 1, 5, -3};
        kadanes(numbers);
    }
}
