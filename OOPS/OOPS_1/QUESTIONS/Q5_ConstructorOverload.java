package OOPS_1.QUESTIONS;
public class Q5_ConstructorOverload {

    static class box {

        int width;
        int height;

        box() {
            this.width = 1;
            this.height = 1;
        }

        box(int width, int height) {
            this.width = width;
            this.height = height;
        }


        int area() {

            return width * height;
        }

    }

    public static void main(String[] args) {
        box b1 = new box();
        System.out.println("Default area = " + b1.area());

        box b2 = new box(3, 4);
        System.out.println("Area = " + b2.area());
    }
}
