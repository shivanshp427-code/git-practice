package TOPIC_13;
import java.util.Scanner;
public class CW05_PrintCharacters {
    public static void printLetters(String str) {
        for(int i = 0; i < str.length(); i++) {
            System.out.print(str.charAt(i) + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        String firstName = "Shivansh";
        String lastName = "Patel";
        String fullName = firstName + " " + lastName;

        printLetters(fullName);
    }
}
