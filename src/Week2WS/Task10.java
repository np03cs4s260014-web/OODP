package Week2WS;

interface Swimable {

    void swim();

}

interface Task10Flyable {

    void fly();

}

class Duck implements Swimable, Task10Flyable {

    @Override
    public void swim() {
        System.out.println("Duck is swimming");
    }

    @Override
    public void fly() {
        System.out.println("Duck is flying");
    }

}

public class Task10 {

    public static void main(String[] args) {

        Duck d1 = new Duck();

        d1.swim();
        d1.fly();
    }
}