package Week2WS;
class Animal{
	void Sound() {
	System.out.println("Animal sound");
}
}
class Dog extends Animal{
	void Sound() {
		System.out.println("Bark");
	}
}
class Cat extends Animal{
	void Sound() {
		System.out.println("Meow");
	}
	
}
public class Hierarchical {
	public static void main(String[] args) {
	Dog d = new Dog();
	Cat c = new Cat();
	
	d.Sound();
	c.Sound();
	}
}
