package src;

public class Circle extends AbstractShape implements CollisionDetector {
	
	private Point center;
	private float radius;
	
	private static int numberOfInstances = 0; 
	
	public Circle() {
		try {
			throw new ShapeArgumentException("No arguments provided."); 
		}
		catch (ShapeArgumentException e) {
			System.out.println(e); 
		}
	}
	
	public Circle(Point c, float r) {
		try {
			this.center = c;
			this.radius = r;
			
			if (!validateCircle()) {
				throw new ShapeArgumentException("Radius is less than or equal to 0."); 
			}
			
			Circle.numberOfInstances++;
		} catch (ShapeArgumentException e) {
			System.out.println(e); 
		}
	}
	
	public Point getCenter() {
		return center;
	}
	
	public float getRadius() {
		return radius;
	}
	
	public static int getNumOfInstances() {
		return Circle.numberOfInstances; 
	}
	
	private boolean validateCircle() {
		if (radius <= 0) {
			return false; 
		}
		return true; 
	}

	// Returns top, bottom, left, and right points on circle
	public Point[] getPoints() {
		Point p1 = new Point(this.getCenter().getX(), 						// top 
				this.getCenter().getY() + this.getRadius());
		Point p2 = new Point(this.getCenter().getX(), 						// bottom 
				this.getCenter().getY() - this.getRadius());
		
		Point p3 = new Point(this.getCenter().getX() + this.getRadius(), 	// right 
				this.getCenter().getY());
		Point p4 = new Point(this.getCenter().getX() - this.getRadius(), 	// left 
				this.getCenter().getY());	
		
		Point[] points = {p1, p2, p3, p4};
		
		return points; 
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
		// Check each side of rectangle for collision with circle
		for (LineSeg side : s.getSides()) {
			if (this.intersect(side)) {
				return true; 
			}
		}
		
		// Store points of circle (cPoints) and rectangle (rPoints)
		Point[] cPoints = this.getPoints();
		Point[] rPoints = s.getPoints();
		
		// Check if circle is fully contained within rectangle (all four points intersect rectangle)
		if (cPoints[0].intersect(s) && cPoints[1].intersect(s) &&
		    cPoints[2].intersect(s) && cPoints[3].intersect(s)) {
			return true; 
		}
		
		// Check if rectangle is fully contained within circle (all four points intersect circle)
		if (rPoints[0].intersect(this) && rPoints[1].intersect(this) &&
		    rPoints[2].intersect(this) && rPoints[3].intersect(this)) {
			return true; 
		}		
		
		// If no test returns true, the shapes do not intersect 
		return false; 
	}

	@Override
	public boolean intersect(Circle s) {
		// Compute the distance between the centers of both circles
		float distance = Helper.distance(this.getCenter(), s.getCenter());
		
		// Circles overlap if distance is less than the sum of radii 
		return distance <= (this.getRadius() + s.getRadius());
	}
}
