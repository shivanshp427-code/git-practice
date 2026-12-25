package OOPS_4.QUESTIONS;

public class Q4_InstanceOfCheck {

    static class Animal {

    }
    static class Dog extends Animal {

    }

    public static void main(String[] args) {

        Animal an = new Dog();
        System.out.println("Is Animal: " + (an instanceof Animal));
    }
}
