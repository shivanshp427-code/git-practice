package TOPIC_10;
import java.util.Scanner;
import java.util.Arrays;
public class HW1_ContainsDuplicate {
    public static boolean containsDuplicate(int[] nums) {
        // Step 1: Sort the array
        Arrays.sort(nums);
        
        // Step 2: Check adjacent elements
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                return true; // Found a duplicate!
            }
        }
        
        // If we finish the loop, all elements are unique
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        
        int[] nums = new int[n];
        System.out.print("Enter elements: ");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        
        boolean result = containsDuplicate(nums);
        System.out.println("Contains duplicate? : " + result);
    }
}
