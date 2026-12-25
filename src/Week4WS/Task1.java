package Week4WS;

public class Task1 {
    public static void main(String[] args) {

        //Exception
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Exception handled: " + e);
        }

        //Error
        try {
            throw new OutOfMemoryError("Memory error example");
        } catch (OutOfMemoryError e) {
            System.out.println("Error demonstrated: " + e);
        }
    }
}