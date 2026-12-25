package TOPIC_12;
import java.util.ArrayList;
public class CW03_ReversePrint {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        ArrayList<Integer> list3 = new ArrayList<>();

        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);


        // Reverse print.
        for(int i = list.size() - 1; i >= 0; i--) {
                System.out.print(list.get(i) + " ");
        }
    }
}
