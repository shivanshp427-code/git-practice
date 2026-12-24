package OOPS_5.p4_nested;

public class N {
    // nested interface

    public interface NestedInterface {
        boolean isOdd(int num);
    }

}

class B2 implements N.NestedInterface {
    @Override
    public boolean isOdd(int num) {
        return (num & 1) == 1;
    }
}

