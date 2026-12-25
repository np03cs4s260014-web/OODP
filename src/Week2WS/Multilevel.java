package Week2WS;

class Person{
	void DisplayInfo(){
		System.out.println("Person Info:");
		
	}
	
}

class Employee extends Person{
	void DisplayRole() {
		System.out.println("Employee");
	}
}

class Manager extends Employee{
	void DisplayDepartment() {
		System.out.println("Manager");
	}
}
public class Multilevel {
	public static void main(String[] args) {
		Manager m = new Manager();
		m.DisplayInfo();
		m.DisplayRole();
		m.DisplayDepartment();
	}
}