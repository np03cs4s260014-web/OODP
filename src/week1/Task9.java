package week1;

import java.util.Scanner;

public class Task9 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter radius of circle: ");
        double radius = input.nextDouble();

        double area = Math.PI * radius * radius;

        System.out.println("Area of circle = " + area);

        input.close();
    }
}