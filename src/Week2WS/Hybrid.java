package Week2WS;

interface Flyable {
    void fly();
}

class Bird implements Flyable {
    public void fly() {
        System.out.println("Bird is flying");
    }
}

class animal {
    void eat() {
        System.out.println("Animal is eating");
    }
}

class Eagle extends animal implements Flyable {
    public void fly() {
        System.out.println("Eagle is flying");
    }
}

public class Hybrid {
    public static void main(String[] args) {
        Eagle e = new Eagle();

        e.eat();
        e.fly();
    }
}