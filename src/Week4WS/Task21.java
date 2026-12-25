package Week4WS;

import java.io.FileReader;
import java.io.IOException;

public class Task21 {

    public static void main(String[] args) {

        FileReader reader = null;

        try {
        	reader = new FileReader("src/Week4WS/data.txt");

            System.out.println("File opened successfully.");

            int character;

            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }

        } catch (IOException e) {

            System.out.println("Error: " + e.getMessage());

        } finally {

            try {
                if (reader != null) {
                    reader.close();
                    System.out.println("\nFile closed successfully.");
                }
            } catch (IOException e) {
                System.out.println("Error closing file.");
            }
        }
    }
}