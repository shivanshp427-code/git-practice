package OOPS_3.QUESTIONS;

public class Q5_EncapsulationAge {
    static class Person {
        private int age;

        void setAge(int a) {
            if (a < 0) {
                System.out.println("Invalid age");
            } else {
                age = a;
            }
        }

        int getAge() {
            return age;
        }
    }

    public static void main(String[] args) {
        Person p = new Person();
        p.setAge(-5);
        p.setAge(20);
        System.out.println("Age = " + p.getAge());
    }
}
