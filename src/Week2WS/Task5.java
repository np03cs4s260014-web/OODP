package Week2WS;

class Task5Animal {

    Task5Animal() {
        System.out.println("Animal created");
    }

}

class Task5Dog extends Task5Animal {

    Task5Dog() {
        super();
        System.out.println("Dog created");
    }

}

public class Task5 {

    public static void main(String[] args) {
    	new Task5Dog();
    	 }
}