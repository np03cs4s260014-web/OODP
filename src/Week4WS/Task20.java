package Week4WS;

public class Task20 {

    static void processData() throws Exception {

        try {
            int result = 10 / 0;

        } catch (ArithmeticException e) {

            throw new Exception("Unable to process data.", e);
        }
    }

    public static void main(String[] args) {

        try {
            processData();

        } catch (Exception e) {

            System.out.println("Main exception: " + e.getMessage());

            System.out.println("Original cause: " + e.getCause());
        }
    }
}