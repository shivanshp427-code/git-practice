package ZSLIDING;

public class Q2 {
    public static int maxSumWindow(int[] arr, int k) {

        int current = 0;
        for (int i = 0; i < k; i++) {
            current += arr[i];
        }
        int max = current;
        for (int i = 1; i <= arr.length - k; i++) {
            current = current - arr[i - 1] + arr[i + k - 1];
            if (current > max) {
                max = current;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] arr = {2, 1, 5, 1, 3, 2};
        int k = 3;
        System.out.println("Max = " + maxSumWindow(arr, k));
    }
}
