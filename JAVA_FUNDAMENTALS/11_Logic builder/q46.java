package CLAUDE_50;

import java.util.Scanner;

public class q46 {
    public static void printReversedWords(String s) {
        int end = s.length();

        for (int i = s.length() - 1; i >= 0; i--) {
            if (s.charAt(i) == ' ') {
                System.out.print(s.substring(i + 1, end) + " ");
                end = i;
            }
        }
        // Edge case: pehla word (ya akela word) bina trailing space ke
        System.out.println(s.substring(0, end));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String s = sc.nextLine();
        printReversedWords(s);
    }
}