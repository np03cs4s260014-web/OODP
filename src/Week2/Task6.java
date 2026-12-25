package Week2;

class Shape{
	String color;
	
	Shape(String color){
	this.color = color;
}			
	void printArea() {
		System.out.println("Area");
}
	
}

class Rectangle extends Shape{
	double length;
	double width;
	
	public Rectangle(String color, double length, double width) {
		super(color);
		this.length=length;
		this.width=width;
	}
	void printArea() {
		super.printArea();
		System.out.println("Area of rectangle is:" + (length*width));
	}
}
public class Task6 {
	public static void main(String[] args) {
		Rectangle r = new Rectangle("Pink", 4,4);
		r.printArea();
		
	}
}
