package OOPS_2;

public class Q_5 {
    static class counter {
        static int total;
        int id;

        counter() {
            total++;
            id = total;
        }

        void display() {

            System.out.println("id = " + id + ", total = " + total);
        }
    }

    public static void main(String[] args) {
        counter c1 = new counter();
        counter c2 = new counter();
        counter c3 = new counter();

        c1.display();
        c2.display();
        c3.display();
        System.out.println("Total objects = " + counter.total);


    }

}
