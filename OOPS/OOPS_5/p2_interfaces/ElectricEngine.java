package OOPS_5.p2_interfaces;

public class ElectricEngine implements Engine{

    @Override
    public void start() {
        System.out.println("electric enigne start");
    }

    @Override
    public void stop() {
        System.out.println("electric engine stop");
    }

    @Override
    public void acc() {
        System.out.println("electric engine accelerate");
    }
}
