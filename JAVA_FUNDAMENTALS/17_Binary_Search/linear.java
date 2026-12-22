package TOPIC_15;

public class linear {
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] numbers = {42, 15, 8, 99, 23, 4};
        int target = 99;

        int index = linearSearch(numbers, target);
        System.out.println("Element found at index: " + index);
    }
}

