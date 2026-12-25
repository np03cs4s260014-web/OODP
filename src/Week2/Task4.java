package Week2;

class Grandparent{
	void displayGrant() {
		System.out.println("I am Greandparent");
	}
}

class Parent extends Grandparent{
	void displayParent() {
		System.out.println("I am Parent");
	}
}
class Child extends Parent{
	void displayChild() {
		System.out.println("I am child");
	}
}
public class Task4 {
	public static void main(String[] args) {
		Child c1 = new Child();
		
		c1.displayGrant();
		c1.displayParent();
		c1.displayChild();
	}

}
