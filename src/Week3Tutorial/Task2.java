package Week3Tutorial;

class AreaCalculator{
	public void calculateArea(int length, int width) {
		System.out.println("Area of Rectangle:" + (length * width));
}
	public void calculateArea(int length) {
	System.out.println("Area of Square:" + (length * length));
}	
	public void calculateArea(double base, double heigth) {
		System.out.println("Area of Triangle:" + (0.5 * base * heigth));
}
}
public class Task2 {
	public static void main(String[] args) {
		AreaCalculator areaCalc = new AreaCalculator();
		areaCalc.calculateArea(5);
		areaCalc.calculateArea(2,3);
		areaCalc.calculateArea(3.2, 4.6);
	}
}
	
