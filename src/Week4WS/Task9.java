package Week4WS;

import java.util.Scanner;

public class Task9 {
	
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        try {

            if (age < 18) {

                throw new IllegalArgumentException(
                    "You must be 18 or older."
                );
            }

            System.out.println("You are eligible.");

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
