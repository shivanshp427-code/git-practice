package OOPS_1.QUESTIONS;

public class Q1_StudentClass {
    static class Student {
        String name;
        int roll;

        Student(String name, int roll) {
            this.name = name;
            this.roll = roll;
        }

        void display() {
            System.out.println("Name: " + name + ", Roll: " + roll);
        }
    }

    public static void main(String[] args) {
        Student s1 = new Student("Shivansh", 3);
        Student s2 = new Student("Patel", 30);

        s1.display();
        s2.display();
    }
}
