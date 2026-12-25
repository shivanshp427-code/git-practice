package OOPS_1.QUESTIONS;
public class Q2_ReferenceAlias {
    static class Student {
        String name;

        Student(String name) {

            this.name = name;
        }
    }

    public static void main(String[] args) {
        Student s1 = new Student("Mercedes");
        System.out.println("s1 name: " + s1.name);
        Student s2 = s1;

        s2.name = "Pagani";
        System.out.println("s1 name after change: " + s1.name);
    }
}

