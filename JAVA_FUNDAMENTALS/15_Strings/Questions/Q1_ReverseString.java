package ZSTRING;
import java.util.Scanner;
public class Q1_ReverseString {
    public static String reverseString(String str) {

        String reversed = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            reversed += str.charAt(i);
        }
        return reversed;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String str = sc.next();
        String ans = reverseString(str);
        System.out.println("Reversed = " + ans);
    }
}
