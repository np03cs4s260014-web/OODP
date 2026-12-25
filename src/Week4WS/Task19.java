package Week4WS;

import java.util.Scanner;

public class Task19 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter your age: ");

            int age = sc.nextInt();

            if (age < 0) {
                System.out.println("Age cannot be negative.");
            } else {
                System.out.println("Your age is: " + age);
            }

        } catch (Exception e) {

            System.out.println("Invalid input! Please enter a number.");

        } finally {

            sc.close();
            System.out.println("Program finished.");
        }
    }
}