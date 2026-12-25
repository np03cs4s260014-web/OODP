package Week4WS;

public class Task14 {

    public static void main(String[] args) {

        try {
            String value = "abc";

            int number = Integer.parseInt(value);
            int result = 100 / number;

            System.out.println("Result: " + result);

        } catch (NumberFormatException | ArithmeticException e) {

            System.out.println("Exception handled: " + e);
        }

        System.out.println("Program continues.");
    }
}