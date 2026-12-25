package Week4WS;

public class Task25 {

    // Using throw keyword
    static void checkAge(int age) {

        if (age < 18) {
            throw new IllegalArgumentException("Age must be 18 or above.");
        }

        System.out.println("You are eligible.");
    }

    // Using throws keyword
    static void readFile() throws java.io.IOException {

        throw new java.io.IOException("Unable to read the file.");
    }

    public static void main(String[] args) {

        // Handling exception from throw
        try {
            checkAge(16);

        } catch (IllegalArgumentException e) {
            System.out.println("Throw example: " + e.getMessage());
        }

        // Handling exception declared using throws
        try {
            readFile();

        } catch (java.io.IOException e) {
            System.out.println("Throws example: " + e.getMessage());
        }

        System.out.println("Program continues.");
    }
}