package Week4WS;

public class Task7 {

    public static void main(String[] args) {

        try {

            // ArithmeticException
            int result = 10 / 0;

            // ArrayIndexOutOfBoundsException
            int[] numbers = {10, 20, 30};
            System.out.println(numbers[5]);

            // NullPointerException
            String name = null;
            System.out.println(name.length());

        } catch (ArithmeticException e) {

            System.out.println("Cannot divide by zero.");

        } catch (ArrayIndexOutOfBoundsException e) {

            System.out.println("Invalid array index.");

        } catch (NullPointerException e) {

            System.out.println("Null value cannot be accessed.");

        } catch (Exception e) {

            System.out.println("Some other exception occurred.");
        }
    }
}
