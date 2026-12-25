package ZARRAYLIST;
import java.util.ArrayList;
import java.util.Scanner;

public class Q8_LongestWord {
    public static void findLongest(ArrayList<String> list) {

        for (int i = list.size() - 1; i >= 0; i--) {
            String word = list.get(i);
            if (word.length() < 3) {
                list.remove(i);
            }
        }
        System.out.println(list);

        if (list.isEmpty()) {
            System.out.println("No words left");
        } else {
            String longest = list.get(0);
            for (int i = 1; i < list.size(); i++) {
                if (list.get(i).length() > longest.length()) {
                    longest = list.get(i);
                }
            }
            System.out.println("Longest = " + longest);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of words: ");
        int n = sc.nextInt();
        ArrayList<String> list = new ArrayList<>();
        System.out.print("Enter words: ");
        for (int i = 0; i < n; i++) {
            list.add(sc.next());
        }
        findLongest(list);
    }
}
