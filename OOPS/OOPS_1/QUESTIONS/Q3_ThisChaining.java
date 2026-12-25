package OOPS_1.QUESTIONS;
public class Q3_ThisChaining {
    static class car {
        String brand;
        int year;

        car() {
            this("Unknown", 2020);
        }

        car(String brand, int year) {
            this.brand = brand;
            this.year = year;
        }

        void show() {
            System.out.println("Brand: " + brand + ", Year: " + year);

        }
    }

    public static void main(String[] args) {
        car c1 = new car();
        c1.show();

        car c2 = new car("Tata", 2018);
        c2.show();
    }
}
