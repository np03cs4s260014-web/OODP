package Week4WS;

public class Task8 {

    public static void main(String[] args) {

        try {

            System.out.println("Outer try block started.");

            // Inner try catch block
            try {

                int result = 10 / 0;

            } catch (ArithmeticException e) {

                System.out.println("Inner catch: Cannot divide by zero.");
            }

            // Another exception in outer try block
            int[] numbers = {10, 20, 30};
            System.out.println(numbers[5]);

        } catch (ArrayIndexOutOfBoundsException e) {

            System.out.println("Outer catch: Invalid array index.");
        }

        System.out.println("Program continues.");
    }
}