package Week2;

class Persons{
	String name;
	int age;
	
	void displayInfo(){
	System.out.println("Name is:" + name);
	System.out.println("Age is:" + age);
	}
}
class Employee extends Persons{
	int employeeID;
	void displayEmployeeInfo() {
		displayInfo();
		System.out.println("Employee ID:" + employeeID);
	}
}
	

public class Task3 {
    public static void main(String[] args) {

        Employee e1 = new Employee();
        e1.name = "Amisha";
        e1.age = 23;
        e1.employeeID = 101;

        e1.displayEmployeeInfo();
    }
}

