package ZSTRING;
import java.util.Scanner;
public class Q8_FirstNonRepeatingChar {
    public static String firstNonRepeatingChar(String str) {
        str = str.toLowerCase();
        int[] freq = new int[26];

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            freq[ch - 'a']++;
        }

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (freq[ch - 'a'] == 1) {
                return "First unique = " + ch;
            }
        }

        return "No unique character";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String str = sc.next();

        System.out.println(firstNonRepeatingChar(str));
        sc.close();
    }
}
