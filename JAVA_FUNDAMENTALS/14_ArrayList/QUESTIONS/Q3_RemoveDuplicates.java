package ZARRAYLIST;
import java.util.ArrayList;
import java.util.Scanner;
public class Q3_RemoveDuplicates {
    public static void removeDuplicates(ArrayList<Integer>list) {
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i = 0; i < list.size(); i++) {
            int num = list.get(i);
            if(!ans.contains(num)) {
                ans.add(num);
            }
        }
        System.out.println(ans);
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size: ");
        int n = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();
        System.out.print("Enter elements: ");
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }
        removeDuplicates(list);
    }
}


