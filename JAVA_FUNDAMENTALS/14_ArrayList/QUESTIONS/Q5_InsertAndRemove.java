package ZARRAYLIST;
import java.util.ArrayList;
import java.util.Scanner;

public class Q5_InsertAndRemove {
    public static void insertAndRemove(ArrayList<Integer> list, int idx, int insertVal, int removeVal){
        list.add(idx, insertVal);

        for(int i = 0; i < list.size(); i++) {
            if(list.get(i) == removeVal) {
                list.remove(i);
                break;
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
        System.out.print("Enter index and value to insert: ");
        int idx = sc.nextInt();
        int insertVal = sc.nextInt();
        System.out.print("Enter value to remove: ");
        int removeVal = sc.nextInt();
        insertAndRemove(list, idx, insertVal, removeVal);
    }
}
