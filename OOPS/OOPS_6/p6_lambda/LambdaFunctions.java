package OOPS_6.p6_lambda;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.Consumer;

public class LambdaFunctions {
    public static void main(String[] args) {
        int[] arr = {3, 4, 52, 1};
        ArrayList<Integer> arrr = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            arrr.add(i + 1);
        }

        //     arr.forEach((item) -> System.out.println(item*2));

        Consumer<Integer> fun = (item) -> System.out.println(item * 2);
        arrr.forEach(fun);

        Operation sum = (a, b) -> a + b;
        Operation sub = (a, b) -> a - b;
        Operation pro = (a, b) -> a * b;
        Operation div = (a, b) -> a / b;

        LambdaFunctions myCalculator = new LambdaFunctions();
        System.out.println(myCalculator.operate(5, 3, sum));
        System.out.println(myCalculator.operate(5, 3, sub));
        System.out.println(myCalculator.operate(5, 3, pro));
        System.out.println(myCalculator.operate(5, 3, div));


    }


    private int operate(int a, int b, Operation op) {
        return op.operation(a, b);
    }
}


interface Operation {
    int operation(int a, int b);
}