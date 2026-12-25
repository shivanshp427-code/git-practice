package TOPIC_10;
import java.util.Scanner;
import java.util.Arrays;
public class HW5_ThreeSum {
    public static void printThreeSum(int[] nums) {
        // Step 1: Sort the array
        Arrays.sort(nums);
        
        boolean found = false;
        
        for (int i = 0; i < nums.length - 2; i++) {
            // Skip duplicates for the first number
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            
            // Step 2: Two Pointers
            int left = i + 1;
            int right = nums.length - 1;
            
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                
                if (sum == 0) {
                    // Print the triplet directly
                    System.out.println("[" + nums[i] + ", " + nums[left] + ", " + nums[right] + "]");
                    found = true;
                    
                    left++;
                    right--;
                    
                    // Skip duplicates for left and right
                    while (left < right && nums[left] == nums[left - 1]) {
                        left++;
                    }
                    while (left < right && nums[right] == nums[right + 1]) {
                        right--;
                    }
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        
        if (!found) {
            System.out.println("No triplets found.");
        }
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
        
        System.out.println("Triplets that sum to 0:");
        printThreeSum(nums);
    }
}
