package OOPS_5.p1_abstractDemo;

public class Son extends Parent{

    public Son(int age) {
        super(age);
    }

    @Override
    void normal() {
        super.normal();
    }

    @Override
    void career() {
        System.out.println("I am going to be a dev");
    }

    @Override
    void partner() {
        System.out.println("I love problems");
    }
}
