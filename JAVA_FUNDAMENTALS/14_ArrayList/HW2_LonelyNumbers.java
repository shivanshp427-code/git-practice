package TOPIC_12;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class HW2_LonelyNumbers {
    public static void findLonely(ArrayList<Integer> list){
        ArrayList<Integer> result = new ArrayList<>();
        Collections.sort(list);
        for(int i = 0; i < list.size(); i++) {
            if((i == 0 || list.get(i) - list.get(i - 1) > 1) && (i == list.size() - 1 || list.get(i + 1) - list.get(i) > 1)){
                result.add(list.get(i));
            }
        }
        System.out.println(result);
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
        findLonely(list);
    }
}

