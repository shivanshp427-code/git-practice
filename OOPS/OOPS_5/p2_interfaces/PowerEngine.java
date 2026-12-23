package OOPS_5.p2_interfaces;

public class PowerEngine implements Engine{

    @Override
    public void start() {
        System.out.println("power engine starts");

    }

    @Override
    public void stop() {
        System.out.println("power enigne stop");
    }

    @Override
    public void acc() {
        System.out.println("power engine accelerate");
    }
}
