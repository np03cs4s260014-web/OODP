package Week2;

class Animal{
	String name;
	double weight;
	String color;
	int age;
	void displayInfo() {
		System.out.println("Name is:" + name);
		System.out.println("Weight is:" + weight);
		System.out.println("Color is:" + color);
		System.out.println("Age is:" + age);
	}
}

class Dog extends Animal{
	String breed;
	boolean isIndoor;
	void displayDogInfo() {
		System.out.println("Breed is:" + breed);
		System.out.println("Is the animal indoor:" + isIndoor);
	}
}

class Cat extends Animal{
	double height;
	void displayCatInfo() {
		System.out.println("Height is:" + height);
	}
}
public class Task5 {
	public static void main(String[] args) {
		Dog d1 = new Dog();
		
		d1.name = "Buddy";
        d1.weight = 15.3;
        d1.color = "Brown";
        d1.age = 3;
        d1.breed = "German Shepherd";
        d1.isIndoor = true;
        
        System.out.println("Dog information");
        d1.displayDogInfo();
        
        Cat c1 = new Cat();
        
        c1.name = "Whiskers";
        c1.weight = 4.5;
        c1.color = "White";
        c1.age = 2;
        c1.height = 25.5;
		
        System.out.println("\nCat information");
        c1.displayCatInfo();
	}
}
