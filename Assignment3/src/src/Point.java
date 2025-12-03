package src;

public class Point extends AbstractShape implements CollisionDetector {
	
	private float x = 0;
	private float y = 0;
	
	private static int numberOfInstances = 0; 
	
	public Point() {
		Point.numberOfInstances++;
	}
	
	public Point(float x, float y) {
		this.x = x;
		this.y = y;
		
		Point.numberOfInstances++; 
	}
	
	public float getX() {
		return x;
	}
	
	public float getY() {
		return y; 
	}

	public static int getNumOfInstances() {
		return Point.numberOfInstances; 
	}	
	
	@Override
	public boolean intersect(Point s) {
		// Two points intersect if they have the same x and y values 
		return (this.getX() == s.getX() &&
				this.getY() == s.getY());
	}

	@Override
	public boolean intersect(LineSeg s) {
		// Check if point is within domain and range of s
		if (this.getX() < s.getDomain()[0] || this.getX() > s.getDomain()[1] ||
			this.getY() < s.getRange()[0] || this.getY() > s.getRange()[1]) {
			return false; 
		}
		
		// Check if s is a vertical line
		// If s is a vertical line, the point must intersect it because it lies within the range and has the same x-value
		if (s.slope() == Float.MAX_VALUE) {
			return true; 
		}
		
		// Check if point satisfies linear equation of s
		return this.getY() == s.slope() * this.getX() + s.intercept(); 
	}

	@Override
	public boolean intersect(Rectangle s) {
		// Check if point lies within domain and range of rectangle 
		return (this.getX() >= s.getDomain()[0] && this.getX() <= s.getDomain()[1] &&
				this.getY() >= s.getRange()[0] && this.getY() <= s.getRange()[1]);
	}

	@Override
	public boolean intersect(Circle s) {
		// Compute distance from point to center of circle
		float distance = Helper.distance(this, s.getCenter());
			
		// Shapes intersect if the distance from the point to center of circle is less than the radius of the circle
		return (distance <= s.getRadius());
	}
	
	@Override 
	public boolean intersect(CompShape s) {
		return s.intersect(this); 	
	}

}
