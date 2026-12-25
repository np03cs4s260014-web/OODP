package week4tutorial;

import java.util.Scanner;
public class UncheckedException {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter num1: ");
		int num1 = sc.nextInt();
		System.out.println("Enter num2: ");
		int num2 = sc.nextInt();
		int [] arr = {1,2,3,4,5};
		try {
			System.out.println(arr[2]);
			int result = num1/num2;
			System.out.println("Result is: " + result);
		}
		catch (ArithmeticException e) {
			System.out.println("ArithemeticException" + e.getMessage());
		}
		
		catch (Exception e) {
			System.out.println("Exception" + e.getMessage());
		}
		System.out.println("Important part of the programming.");
		System.out.println("Important part of the programming.");
		System.out.println("Important part of the programming.");
		
		 sc. close();
		
	}

}