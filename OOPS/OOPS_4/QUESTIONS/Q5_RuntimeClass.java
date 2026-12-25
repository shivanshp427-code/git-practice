package OOPS_4.QUESTIONS;

public class Q5_RuntimeClass {

    static class Animal {

    }

    static class Dog extends Animal {

    }

    public static void main(String[] args) {
        Animal an = new Dog();

        System.out.println("Class: " + an.getClass().getSimpleName());
    }
}