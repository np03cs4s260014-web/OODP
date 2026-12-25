package week4tutorial;

public class AgeException extends RuntimeException {
	public AgeException() {
		super("Age is not eligible");
	}

}