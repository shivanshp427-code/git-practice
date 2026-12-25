package TOPIC_12;
import java.util.ArrayList;
import java.util.Scanner;
public class HW4_BeautifulArray {
    public static ArrayList<Integer> beautifulArray(int n) {
        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(1);

        while (ans.size() < n) {
            ArrayList<Integer> temp = new ArrayList<>();

            for (int x : ans) {
                if (2 * x - 1 <= n) {
                    temp.add(2 * x - 1);
                }
            }
            for (int x : ans) {
                if (2 * x <= n) {
                    temp.add(2 * x);
                }
            }
            ans = temp;
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        System.out.println(beautifulArray(n));
    }
}
