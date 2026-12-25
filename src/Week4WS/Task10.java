package Week4WS;

import java.io.IOException;

public class Task10 {

    // Method declaring an exception using throws
    static void readFile() throws IOException {

        throw new IOException("Unable to read file.");
    }

    public static void main(String[] args) {

        try {

            readFile();

        } catch (IOException e) {

            System.out.println("Exception handled: " + e.getMessage());
        }
    }
}