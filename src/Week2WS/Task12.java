package Week2WS;

interface Task12A {

    default void show() {
        System.out.println("Interface A");
    }
}

interface Task12B {

    default void show() {
        System.out.println("Interface B");
    }
}

class Task12C implements Task12A, Task12B {

    @Override
    public void show() {
        Task12A.super.show();
        Task12B.super.show();
    }
}

public class Task12 {

    public static void main(String[] args) {

        Task12C c1 = new Task12C();

        c1.show();
    }
}