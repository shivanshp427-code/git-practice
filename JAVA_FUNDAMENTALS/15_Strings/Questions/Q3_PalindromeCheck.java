package ZSTRING;
import java.util.Scanner;
public class Q3_PalindromeCheck {
    public static boolean isPalindrome(String str){
        int n = str.length();

        for(int i = 0; i < n/2; i++) {
            if (str.charAt(i) != str.charAt(n - 1 - i)) {
                return false; // Beech me hi reject!
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String str = sc.next();
        str = str.toLowerCase();

        if (isPalindrome(str)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a palindrome");
        }
    }
}
