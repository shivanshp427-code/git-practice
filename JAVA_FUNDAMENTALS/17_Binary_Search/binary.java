package TOPIC_15;

public class binary {
    public static int binarySearch(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == target) {
                return mid;
            }
            else if (arr[mid] < target) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] sortedNumbers = {4, 8, 15, 16, 23, 42};
        int target = 23;

        int index = binarySearch(sortedNumbers, target);
        System.out.println("Element found at index: " + index); // Output: 4
    }
}

