package TOPIC_12;
import java.util.ArrayList;
import java.util.Scanner;

public class HW1_MonotonicArrayList {
    public static boolean isMonotonic(ArrayList<Integer> A) {
        boolean inc = true;
        boolean dec = true;

        for (int i = 0; i < A.size() - 1; i++) {
            if (A.get(i) > A.get(i + 1)) {
                inc = false;
            }
            if (A.get(i) < A.get(i + 1)) {
                dec = false;
            }
        }

        return inc || dec;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size: ");
        int n = sc.nextInt();
        ArrayList<Integer> nums = new ArrayList<>();
        System.out.print("Enter elements: ");
        for (int i = 0; i < n; i++) {
            nums.add(sc.nextInt());
        }
        System.out.println(isMonotonic(nums));
    }
}
