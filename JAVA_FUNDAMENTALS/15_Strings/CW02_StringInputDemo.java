package TOPIC_13;
import java.util.Scanner;
public class CW02_StringInputDemo {
    public static void main(String[] args) {
       char arr[] = {'a', 'b', 'c', 'd'};
       String str = "abcd";
       String str2 = new String("xyz");

       // STRINGS ARE IMMUTABLE.

        Scanner sc = new Scanner(System.in);
        String name;
        System.out.print("Enter name: ");
        name = sc.nextLine();
        System.out.println(name);
    }
}
