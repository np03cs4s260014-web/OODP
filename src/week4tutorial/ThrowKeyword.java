package week4tutorial;

public class ThrowKeyword {
	public static void main(String[] args) {
		try {
			ageVerification(16);	
		}
		catch (AgeException e) {
			System.out.println(e.getMessage());
		}
	}
	
	static void ageVerification(int age) {
		
		if(age<18) {
			throw new AgeException();
			}
		else {
			System.out.println("You are eligible");
		}
	}
}
