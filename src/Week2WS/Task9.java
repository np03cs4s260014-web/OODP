package Week2WS;

interface Runnable {

    void run();

}

class Task9Car implements Runnable {

    @Override
    public void run() {
        System.out.println("Car is running.");
    }

}

public class Task9 {

    public static void main(String[] args) {

        Task9Car c1 = new Task9Car();

        c1.run();

    }

}