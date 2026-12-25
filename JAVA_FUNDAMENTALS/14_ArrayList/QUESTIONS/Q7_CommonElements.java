package ZARRAYLIST;
import java.util.ArrayList;
import java.util.Scanner;
public class Q7_CommonElements {
    public static void printCommon(ArrayList<Integer> list1, ArrayList<Integer> list2) {
        ArrayList<Integer> result = new ArrayList<>();
        for(int i = 0; i < list1.size(); i++) {
            int num = list1.get(i);
            if(list2.contains(num) && !result.contains(num)) {
                result.add(num);
            }

        }
        System.out.println(result);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of first list: ");
        int n = sc.nextInt();
        ArrayList<Integer> list1 = new ArrayList<>();
        System.out.print("Enter elements: ");
        for (int i = 0; i < n; i++) {
            list1.add(sc.nextInt());
        }
        System.out.print("Enter size of second list: ");
        int s = sc.nextInt();
        ArrayList<Integer> list2 = new ArrayList<>();
        System.out.print("Enter elements: ");
        for (int i = 0; i < s; i++) {
            list2.add(sc.nextInt());
        }
        printCommon(list1, list2);
    }
}
