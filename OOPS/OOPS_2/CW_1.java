// JAVA CONSTRUCTOR.

package OOPS_2;

class Student {
    String name;

    // Constructor
    Student(String name) {
        this.name = name;
    }

    void display() {
        System.out.println("Name: " + name);
    }
}

public class CW_1 {
    public static void main(String[] args) {
        Student s1 = new Student("Shivansh");
        s1.display();
    }
}
