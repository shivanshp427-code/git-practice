package ZSTRING;
import java.util.Scanner;
public class Q6_CountWords {
    public static int countWords(String str) {
        boolean inword = false;
        int count = 0;

        for(int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if(ch == ' ') {
                inword = false;
            }
            else if(inword == false) {
                inword = true;
                count++;
            }

        }

        return count;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter sentence: ");
        String str = sc.nextLine();
        System.out.println("Words = " + countWords(str));
    }

}
