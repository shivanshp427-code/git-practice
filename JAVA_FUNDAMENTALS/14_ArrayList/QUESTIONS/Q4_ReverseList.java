package ZARRAYLIST;
import java.util.ArrayList;
import java.util.Scanner;
public class Q4_ReverseList {
    public static void reverse(ArrayList<Integer> list) {
        int left = 0;
        int right = list.size()-1;

        while(left < right) {
            int temp = list.get(left);
            list.set(left, list.get(right));
            list.set(right, temp);

            left++;
            right--;

        }
        System.out.println(list);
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
        reverse(list);
    }
}
