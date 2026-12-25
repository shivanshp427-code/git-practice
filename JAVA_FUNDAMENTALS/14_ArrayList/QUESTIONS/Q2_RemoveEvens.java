package ZARRAYLIST;
import java.util.ArrayList;
import java.util.Scanner;
public class Q2_RemoveEvens {
   public static void removeEvens(ArrayList<Integer> list) {
       for(int i = list.size() - 1; i >= 0; i--) {
           if(list.get(i) % 2 == 0) {
               list.remove(i);
           }
       }
       System.out.println(list);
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

        removeEvens(list);
    }
}

