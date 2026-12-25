package OOPS_5.QUESTIONS;

public class Q4_IntStaticMtd {
    interface Flyable {

        static String version() {
            return "Flyable v1";
        }
    }

     public static void main(String[] args) {
         System.out.println(Flyable.version());
    }
}
