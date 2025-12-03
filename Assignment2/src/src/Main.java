package src;

public class Main {

	public static void main(String[] args) {
		System.out.println("Line segment with no parameters:");
		LineSeg ls1 = new LineSeg(); 
		System.out.println("Line segment with coinciding points: ");
		LineSeg ls2 = new LineSeg(new Point(), new Point()); 
		
		System.out.println("Circle with no parameters: "); 
		Circle c1 = new Circle();
		System.out.println("Circle with negative radius: ");
		Circle c2 = new Circle(new Point(), -1);
		
		System.out.println("Rectangle with no parameters: ");
		Rectangle r1 = new Rectangle();
		System.out.println("Rectangle with left >= right: " );
		Rectangle r2 = new Rectangle(new Point(1, 3), new Point(1, 3), new Point(0, 3), new Point(0, 3)); 
		System.out.println("Rectangle with bottom >= top: ");
		Rectangle r3 = new Rectangle(new Point(1, 3), new Point(2, 3), new Point(1, 3), new Point(2, 3)); 
			
		System.out.println("Creating LineSeg, Circle, and Rectangle with valid parameters (no exceptions should be triggered)...");
		LineSeg ls3 = new LineSeg(new Point(), new Point(1, 1)); 
		Circle c3 = new Circle(new Point(), 1); 
		Rectangle r4 = new Rectangle(new Point(0, 1), new Point(1, 1), new Point(), new Point(1, 0)); 

	}
}
