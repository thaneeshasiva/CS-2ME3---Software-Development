package src;

public class Rectangle extends AbstractShape implements CollisionDetector {
	private Point p1; // top left
	private Point p2; // top right
	private Point p3; // bottom left
	private Point p4; // bottom right
	
	private static int numberOfInstances = 0;
	
	public Rectangle() {
		try {
			throw new ShapeArgumentException("No arguments provided.");
		} catch (ShapeArgumentException e) {
			System.out.println(e); 
		}
	}
	
	public Rectangle(Point p1, Point p2, Point p3, Point p4) {
		try {
			this.p1 = p1;
			this.p2 = p2;
			this.p3 = p3;
			this.p4 = p4;
			
			if (!validateRectangle()) {
				throw new ShapeArgumentException("Invalid dimensions for rectangle.");
			}
			
			Rectangle.numberOfInstances++; 
		} catch (ShapeArgumentException e) {
			System.out.println(e); 
		}
	}
	
	public Point getP1() {
		return p1;
	}

	public Point getP2() {
		return p2;
	}
	
	public Point getP3() {
		return p3;
	}
	
	public Point getP4() {
		return p4;
	}
	
	public static int getNumOfInstances() {
		return Rectangle.numberOfInstances; 
	}
	
	private boolean validateRectangle() {
		if (p1.getX() >= p2.getX() || p3.getX() >= p2.getX() || 
				p1.getX() >= p4.getX() || p3.getX() >= p4.getX()) {
			return false;
		}
		if (p3.getY() >= p1.getY() || p4.getY() >= p1.getY() ||
				p3.getY() >= p2.getY() || p4.getY() >= p2.getY()) {
			return false;
		}
		return true; 
	}
	
	// Returns domain in closed-interval form, {x1, x2}, such that x1 <= x2
	public float[] getDomain() {
		float[] xValues = {this.getP1().getX(), this.getP2().getX(), 
				this.getP3().getX(), this.getP4().getX()}; 
		
		float x1 = Helper.min(xValues);
		float x2 = Helper.max(xValues);
		
		float[] domain = {x1, x2};
		
		return domain; 
	}
	
	// Returns range in closed-interval form, {y1, y2}, such that y1 <= y2
	public float[] getRange() {
		float[] yValues = {this.getP1().getY(), this.getP2().getY(), 
				this.getP3().getY(), this.getP4().getY()}; 
		
		float y1 = Helper.min(yValues);
		float y2 = Helper.max(yValues);
		
		float[] range = {y1, y2};
		
		return range; 
	}
	
	// Returns a list of rectangle's points 
	public Point[] getPoints() {
		Point[] points = {this.getP1(), this.getP2(), this.getP3(), this.getP4()};
		
		return points; 
	}
	
	// Returns a list of rectangle's line segments set
	public LineSeg[] getSides() {
		LineSeg l1 = new LineSeg(new Point (this.getDomain()[0], this.getRange()[0]),
				new Point (this.getDomain()[1], this.getRange()[0]));
		
		LineSeg l2 = new LineSeg(new Point (this.getDomain()[1], this.getRange()[0]),
				new Point (this.getDomain()[1], this.getRange()[1]));
		
		LineSeg l3 = new LineSeg(new Point (this.getDomain()[1], this.getRange()[1]),
				 new Point (this.getDomain()[0], this.getRange()[1]));
		
		LineSeg l4 = new LineSeg(new Point (this.getDomain()[0], this.getRange()[1]),
				 new Point (this.getDomain()[0], this.getRange()[0]));
		
		LineSeg[] sides = {l1, l2, l3, l4};
		
		return sides; 
	}

	@Override
	public boolean intersect(Point s) {
		return s.intersect(this);
	}

	@Override
	public boolean intersect(LineSeg s) {
		return s.intersect(this); 
	}

	@Override
	public boolean intersect(Rectangle s) {
		// Check if any of the points in this rectangle intersect s, or vice versa 
		for (int i = 0; i < 4; i++) {
			if (s.getPoints()[i].intersect(this) || this.getPoints()[i].intersect(s)) {
				return true; 
			}
		}
		
		// If the previous test did not return true, the rectangles do not intersect
		return false; 
	}

	@Override
	public boolean intersect(Circle s) {
		return s.intersect(this); 
	}
	
}
