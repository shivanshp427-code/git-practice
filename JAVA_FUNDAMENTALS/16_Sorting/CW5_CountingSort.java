package TOPIC_14;

import static TOPIC_14.CW1_BubbleSort.printArr;
import static java.lang.IO.print;

public class CW5_CountingSort {
    public static void countingSort(int [] arr) {
        int largest = Integer.MIN_VALUE;

        for(int i = 0; i < arr.length; i++) {
            largest = Math.max(largest, arr[i]);

        }

        int count[] = new int[largest + 1];
        for(int i = 0; i < arr.length; i++) {
            count[arr[i]]++;

        }
        int j = 0;
        for(int i = 0; i < count.length; i++) {
            while(count[i] > 0) {
                arr[j] = i;
                j++;
                count[i]--;

            }
        }
    }

    public static void main(String[] args) {
        int arr[] = {5, 4, 1, 3, 2};
        countingSort(arr);
        printArr(arr);
    }
}
