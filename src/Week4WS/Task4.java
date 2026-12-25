package Week4WS;

public class Task4 {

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
            System.out.println("ArithmeticException handled.");

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException handled.");

        } catch (NullPointerException e) {
            System.out.println("NullPointerException handled.");
        }
    }
}