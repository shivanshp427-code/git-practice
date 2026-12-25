package ZARRAYLIST;
import java.util.ArrayList;
import java.util.Scanner;
public class Q1_PrintListAndSize {
    public static void printListAndSize(ArrayList<Integer> list) {
        System.out.println(list);
        System.out.println("Size = " + list.size());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size: ");
        int n = sc.nextInt();

        ArrayList<Integer> list = new ArrayList<>();
        System.out.print("Enter elements: ");
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        printListAndSize(list);
    }
}
