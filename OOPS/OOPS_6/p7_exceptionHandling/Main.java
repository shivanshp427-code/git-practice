package OOPS_6.p7_exceptionHandling;

public class Main {
    public static void main(String[] args) {
        int a = 5;
        int b = 0;
        try {
            //      divide(a, b);
            String name = "shivansh";
            if (name.equals("shivansh")) {
                throw new MyException("name is shivansh");
            }
        } catch (MyException e) {
            System.out.println(e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("normal exception");
        } finally {
            System.out.println("this will always excecute");
        }
    }

    static int divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("please do no divide by 0");
        }
        return a / b;
    }
}
