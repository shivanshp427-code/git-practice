package CLAUDE_50;
import java.util.Scanner;

public class q40 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        String s = sc.next();

        // Handle negative numbers if any
        if (s.startsWith("-")) {
            s = s.substring(1);
        }

        int maxRun = 1;
        char maxDigit = s.charAt(0);
        int currentRun = 1;

        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                currentRun++;
            } else {
                if (currentRun > maxRun) {
                    maxRun = currentRun;
                    maxDigit = s.charAt(i - 1);
                }
                currentRun = 1;
            }
        }

        // Trap: aakhri run ko update karna mat bhoolna
        if (currentRun > maxRun) {
            maxRun = currentRun;
            maxDigit = s.charAt(s.length() - 1);
        }

        System.out.println("Digit " + maxDigit + " appears " + maxRun + " times in a row");
    }
}