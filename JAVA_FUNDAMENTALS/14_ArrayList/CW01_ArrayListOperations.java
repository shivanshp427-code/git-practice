package TOPIC_12;
import java.util.ArrayList;
public class CW01_ArrayListOperations {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        ArrayList<Integer> list3 = new ArrayList<>();

        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        list.add(1, 9);  //O(n). tnc in this add operation.

        System.out.println(list);

        // .Get operation
        int element = list.get(2);
        System.out.println(element);

        // .remove operation
        list.remove(2);
        System.out.println(list);

        // .set operation
        list.set(2, 10);
        System.out.println(list);

    }

}
