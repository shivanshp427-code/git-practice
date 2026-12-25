package TOPIC_13;

import java.util.Scanner;

public class CW01_StringFundamentals {
    public static void main(String[] args) {
        // 1. Declaration and Initialization
        char arr[] = {'a', 'b', 'c', 'd'};
        String str1 = "abcd";
        String str2 = new String("xyz");

        // Note: Strings in Java are IMMUTABLE

        // 2. Taking Input
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a line of text: ");
        // sc.next() reads a single token/word
        // sc.nextLine() reads an entire line including spaces
        String line = sc.nextLine();
        System.out.println("You entered: " + line);

        // 3. String Length (.length())
        String fullName = "Tony Stark";
        System.out.println("Length of '" + fullName + "': " + fullName.length());

        // 4. Concatenation (+)
        String firstName = "Tony";
        String lastName = "Stark";
        String combined = firstName + " " + lastName;
        System.out.println("Concatenated: " + combined);

        // 5. charAt(index) method & traversal
        System.out.println("Character at index 0: " + fullName.charAt(0));
        System.out.print("All characters: ");
        for (int i = 0; i < fullName.length(); i++) {
            System.out.print(fullName.charAt(i) + " ");
        }
        System.out.println();

        sc.close();
    }
}
