package TOPIC_10;
import java.util.Scanner;
public class CW02_ArrayInputUpdate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int marks[] = new int[100];
        marks[0] = sc.nextInt();
        marks[1] = sc.nextInt();
        marks[2] = sc.nextInt();

        System.out.println("phy : " + marks[0]);
        System.out.println("chem : " + marks[1]);
        System.out.println("maths : " + marks[2]);

        marks[2] = marks[2] + 1; // UPDATION.
        System.out.println("maths : " + marks[2]);
    }
}
