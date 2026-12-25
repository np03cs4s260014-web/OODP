package Week2WS;

class Task6Vehicle {

    void start() {
        System.out.println("Vehicle started");
    }

}

class Task6Car extends Task6Vehicle {

    @Override
    void start() {
        super.start();
        System.out.println("Car started");
    }

}

public class Task6 {

    public static void main(String[] args) {

        Task6Car c1 = new Task6Car();
        c1.start();

    }

}