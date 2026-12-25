package Week4WS;

import java.io.FileReader;
import java.io.IOException;

public class Task5 {

    public static void main(String[] args) {

        // Checked Exception
        try {
            FileReader file = new FileReader("data.txt");
            file.close();

            System.out.println("File opened successfully.");

        } catch (IOException e) {
            System.out.println("Checked exception handled.");
        }

        // Unchecked Exception
        try {
            int result = 10 / 0;

        } catch (ArithmeticException e) {
            System.out.println("Unchecked exception handled.");
        }
    }
}