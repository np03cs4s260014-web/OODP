package Week4WS;

public class Task12 {

    static int returnFromTry() {
        try {
            System.out.println("Inside try block.");
            return 10;
        } finally {
            System.out.println("Finally executed after try.");
        }
    }

    static int returnFromCatch() {
        try {
            int result = 10 / 0;
            return result;
        } catch (ArithmeticException e) {
            System.out.println("Inside catch block.");
            return 20;
        } finally {
            System.out.println("Finally executed after catch.");
        }
    }

    public static void main(String[] args) {

        int first = returnFromTry();
        System.out.println("Returned value: " + first);

        System.out.println("----------------");

        int second = returnFromCatch();
        System.out.println("Returned value: " + second);
    }
}