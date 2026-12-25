package Week4WS;

// Custom checked exception
class MyCheckedException extends Exception {

    public MyCheckedException(String message) {
        super(message);
    }
}

public class Task17 {

    // Method that throws a custom checked exception
    static void checkAge(int age) throws MyCheckedException {

        if (age < 18) {
            throw new MyCheckedException("Age must be 18 or above.");
        }

        System.out.println("You are eligible.");
    }
    public static void main(String[] args) {

        // Checked exception
        try {
            checkAge(16);

        } catch (MyCheckedException e) {
            System.out.println("Checked exception: " + e.getMessage());
        }

        // Unchecked exception
        try {
            int result = 10 / 0;

        } catch (ArithmeticException e) {
            System.out.println("Unchecked exception: " + e);
        }

        System.out.println("Program continues.");
    }
}