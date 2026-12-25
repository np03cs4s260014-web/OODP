package week1;

import java.util.Scanner;

public class Task8 {
	public static void main(String[] args) {

		Scanner input = new Scanner(System.in);
		 System.out.print("Enter first number: ");
	        int a = input.nextInt();

	        System.out.print("Enter second number: ");
	        int b = input.nextInt();

	        int addition = a + b;
	        int subtraction = a - b;
	        int multiplication = a * b;

	        System.out.println("Addition = " + addition);
	        System.out.println("Subtraction = " + subtraction);
	        System.out.println("Multiplication = " + multiplication);

	        if (b != 0) {
	            double division = (double) a / b;
	            System.out.println("Division = " + division);
	        } else {
	            System.out.println("Division is not possible by zero.");
	        }

		    input.close();
	}
}