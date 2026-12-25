package TOPIC_14;
import java.util.Scanner;
public class CW1_BubbleSort {
    public static void bubbleSort(int [] arr) {
        for(int turn = 0; turn < arr.length-1; turn++) {
            for(int j = 0; j < arr.length-1-turn; j++) {
                if(arr[j] > arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }
    public static void printArr(int arr []) {
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size: ");
        int n = sc.nextInt();
        System.out.print("Enter element: ");
        int [] arr = new int [n];
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        bubbleSort(arr);
        printArr(arr);
    }
}
