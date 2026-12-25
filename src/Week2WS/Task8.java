package Week2WS;

abstract class Appliance {

    void turnOn() {
        System.out.println("Appliance is turned on");
    }

    abstract void operate();

}

class WashingMachine extends Appliance {

    @Override
    void operate() {
        System.out.println("Washing machine is operating");
    }

}

public class Task8 {

    public static void main(String[] args) {

        WashingMachine w1 = new WashingMachine();

        w1.turnOn();
        w1.operate();

    }

}