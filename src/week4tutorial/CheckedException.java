package week4tutorial;
import java.io.*;
public class CheckedException {
	public static void main(String []args) {
		
		try {
			FileReader fr = new FileReader("abc.txt");
			System.out.println("File opened successfully");
			fr.close();
		} catch (IOException e) {
			System.out.println(e.getMessage());
		}
	}
}