package TOPIC_14;
import java.util.Scanner;
import static TOPIC_14.CW1_BubbleSort.printArr;

public class CW3_InsertionSort {
    public static void insertionSort(int arr[]){
        for(int i = 0; i  < arr.length; i++) {
            int curr = arr[i];
            int prev = i - 1;

            while (prev >= 0 && arr[prev] > curr) {
                arr[prev + 1] = arr[prev];
                prev--;
            }
            arr[prev + 1] = curr;
        }
    }
    public static void main(String[] args) {

        int arr[] = {5, 4, 1, 3, 2};
        insertionSort(arr);
        printArr(arr);
    }
}
