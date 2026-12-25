package Week4WS;

import java.io.IOException;

public class Task15 {

    static void method1() throws IOException {
        System.out.println("Inside method1.");
        throw new IOException("Something went wrong!");
    }

    static void method2() throws IOException {
        System.out.println("Inside method2.");
        method1();
    }

    public static void main(String[] args) {

        try {
            method2();
        } catch (IOException e) {
            System.out.println("Exception handled: " + e.getMessage());
        }

        System.out.println("Program continues.");
    }
}