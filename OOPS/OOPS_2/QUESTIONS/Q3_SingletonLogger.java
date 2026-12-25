package OOPS_2.QUESTIONS;

public class Q3_SingletonLogger {
    static class Logger {
        private static Logger instance;

        private Logger() {

        }
        public static Logger getInstance() {
            if (instance == null) {
                instance = new Logger();
            }
            return instance;
        }
    }

    public static void main(String[] args) {
        Logger l1 = Logger.getInstance();
        Logger l2 = Logger.getInstance();

        System.out.println("Same object: " + (l1 == l2));
    }
}