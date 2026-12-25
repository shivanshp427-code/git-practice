package ZSTRING;
import java.util.Scanner;
public class Q5_CharFrequency {
    public static void printCharFrequency(String str) {
        str = str.toLowerCase();
        int[] freq = new int[26];

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            freq[ch - 'a']++;
        }

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            int index = ch - 'a';

            if (freq[index] > 0) {
                System.out.println(ch + " = " + freq[index]);
                freq[index] = 0;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String str = sc.next();

        printCharFrequency(str);

    }
}