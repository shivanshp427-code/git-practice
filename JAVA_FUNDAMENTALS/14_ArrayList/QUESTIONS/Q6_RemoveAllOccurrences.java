package ZARRAYLIST;
import java.util.ArrayList;
import java.util.Scanner;
public class Q6_RemoveAllOccurrences {
    public static void removeAllOccurrences(ArrayList<Integer> list, int x){
        for(int i =list.size() - 1; i >= 0; i--) {
            if(list.get(i) == x) {
                list.remove(i);
            }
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
          System.out.print("Enter x: ");
          int x = sc.nextInt();
        removeAllOccurrences(list, x);
    }
}
