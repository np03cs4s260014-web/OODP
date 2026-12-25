package week1;

import java.util.Scanner;

public class Task10 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter quantity of items: ");
        int quantity = input.nextInt();

        System.out.print("Enter price per item: ");
        double price = input.nextDouble();

        double totalCost = quantity * price;

        System.out.println("Total purchasing cost = " + totalCost);

        input.close();
    }
}