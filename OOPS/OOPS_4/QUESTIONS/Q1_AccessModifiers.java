package OOPS_4.QUESTIONS;

public class Q1_AccessModifiers {

    static class Person {
        private String name;
        public String city;

        // Constructor se dono set karo
        public Person(String name, String city) {
            this.name = name;
            this.city = city;
        }

        // Getter getName()
        public String getName() {
            return name;
        }
    }

    public static void main(String[] args) {
        Person p = new Person("Ravi", "Delhi");

        // name private hai toh getter se access kiya, city public hai toh directly
        System.out.println("Name: " + p.getName() + ", City: " + p.city);
    }
}
