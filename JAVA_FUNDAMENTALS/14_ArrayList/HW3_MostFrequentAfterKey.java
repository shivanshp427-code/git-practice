package TOPIC_12;
import java.util.ArrayList;
import java.util.Scanner;
public class HW3_MostFrequentAfterKey {
    public static int mostFrequent(ArrayList<Integer> nums, int key) {
        int[] count = new int[1001];

        for(int i = 0; i < nums.size() - 1; i++) {
            if(nums.get(i) == key) {
                int target = nums.get(i + 1);
                count [target]++;
            }
        }
        int maxCount = 0;
        int ans = 0;

        for(int i = 0; i <= 1000; i++) {
            if (count[i] > maxCount) {
                maxCount = count[i]; ans = i;
            }
        }

        return ans;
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
        System.out.print("key = ");
        int key = sc.nextInt();
        System.out.println(mostFrequent(nums, key));

    }
}
