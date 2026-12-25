package Week4WS;

import java.util.Scanner;

public class Task24 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter first number: ");
            int num1 = sc.nextInt();

            System.out.print("Enter second number: ");
            int num2 = sc.nextInt();

            int result = num1 / num2;

            System.out.println("Division result: " + result);

        } catch (ArithmeticException e) {

            System.out.println("Error: Cannot divide by zero.");

        } catch (Exception e) {

            System.out.println("Error: Please enter valid numbers.");

        } finally {

            sc.close();
            System.out.println("Program execution completed.");
        }

        System.out.println("Thank you for using the program.");
    }
}