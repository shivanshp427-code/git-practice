package ZSTRING;
import java.util.Scanner;
public class Q7_ReverseWords {
    public static String reverseWords(String str) {
        str = str.trim();

        if (str.isEmpty()) {
            return "";
        }
        String[] words = str.split("\\s+");
        String ans = "";

        for (int i = words.length - 1; i >= 0; i--) {
            ans += words[i];
            if (i > 0) {
                ans += " ";
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter sentence: ");
        String str = sc.nextLine();
        System.out.println(reverseWords(str));
        sc.close();
    }
}
