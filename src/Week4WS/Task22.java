package Week4WS;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Task22 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter filename: ");
        String filename = sc.nextLine();

        try {
            File file = new File(filename);
            Scanner reader = new Scanner(file);

            System.out.println("File contents:");

            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }

            reader.close();

        } catch (FileNotFoundException e) {

            System.out.println("Error: File not found!");

        } finally {
            sc.close();
            System.out.println("Program finished.");
        }
    }
}