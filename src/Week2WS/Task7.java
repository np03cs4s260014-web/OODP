package Week2WS;

abstract class Task7Shape {

    abstract void area();

}

class Task7Circle extends Task7Shape {

    double radius = 5;

    @Override
    void area() {
        double result = 3.14 * radius * radius;
        System.out.println("Circle Area: " + result);
    }

}

class Task7Rectangle extends Task7Shape {

    double length = 10;
    double width = 5;

    @Override
    void area() {
        double result = length * width;
        System.out.println("Rectangle Area: " + result);
    }

}

public class Task7 {

    public static void main(String[] args) {

        Task7Circle c1 = new Task7Circle();
        Task7Rectangle r1 = new Task7Rectangle();

        c1.area();
        r1.area();

    }

}