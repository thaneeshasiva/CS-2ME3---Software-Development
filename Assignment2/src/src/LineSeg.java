package src;

public class LineSeg extends AbstractShape implements CollisionDetector {
	
	private Point begin;
	private Point end;
	
	private static int numberOfInstances = 0;
	
	public LineSeg() {
		try {
			throw new ShapeArgumentException("No arguments provided.");
		} catch (ShapeArgumentException e) {
			System.out.println(e); 
		}
	}
	
	public LineSeg(Point b, Point e) {
		try {
			this.begin = b; 
			this.end = e; 
			
			if (!validateLineSeg()) {
				throw new ShapeArgumentException("Begin intersects end."); 
			}
			
			LineSeg.numberOfInstances++; 
		} catch (ShapeArgumentException ex) {
			System.out.println(ex); 
		}
	}
	
	public Point getBegin() {
		return begin;
	}
	
	public Point getEnd() {
		return end; 
	}
	
	public static int getNumOfInstances() {
		return LineSeg.numberOfInstances; 
	}
	
	private boolean validateLineSeg() {
		if (begin.intersect(end)) {
			return false; 
		}
		return true; 
	}
	
	// Returns domain in closed-interval form, {x1, x2}, such that x1 <= x2
	public float[] getDomain() {
		float[] xValues = {this.getBegin().getX(), this.getEnd().getX()};
		
		float min = Helper.min(xValues);
		float max = Helper.max(xValues);
		
		float[] domain = {min, max};
		
		return domain;
	}
	
	// Returns range in closed-interval form, {y1, y2}, such that y1 <= y2
	public float[] getRange() {
		float[] yValues = {this.getBegin().getY(), this.getEnd().getY()};
		
		float min = Helper.min(yValues);
		float max = Helper.max(yValues);
		
		float[] range = {min, max};
		
		return range; 
	}

	// Returns float approximation of slope 
	public float slope() {
		float deltaX = this.getEnd().getX() - this.getBegin().getX();
		float deltaY = this.getEnd().getY() - this.getBegin().getY();
		
		// If deltaX = 0 (vertical line), slope is 'infinity' 
		if (deltaX == 0) {
			return Float.MAX_VALUE;
		}
		
		return deltaY / deltaX; 
	}
	
	// Returns float approximation of y-intercept 
	public float intercept() {
		// Throw ArithmeticException for calculating y-intercept of vertical lines 
		if (this.slope() == Float.MAX_VALUE) {
			throw new ArithmeticException("Vertical line segment"); 
		}
		// Compute and return y-intercept (y - mx, derived from slope-intercept formula)
		return this.getBegin().getY() - this.slope() * this.getBegin().getX(); 
	}
	
	@Override
	public boolean intersect(Point s) {
		return s.intersect(this);
	}

	@Override
	public boolean intersect(LineSeg s) {
		// Check if s is a vertical line
		if (s.slope() == Float.MAX_VALUE) {
			// If this line is vertical, check if ranges overlap
			if (this.slope() == Float.MAX_VALUE) {
				return Helper.overlap(this.getRange(), s.getRange());
			}
			// Otherwise, check if point (x, _) lies on s and this line segment
			float xIntersect = s.getBegin().getX();
			float yIntersect = this.slope() * xIntersect + this.intercept();
			
			Point intersection = new Point (xIntersect, yIntersect);
			
			return intersection.intersect(s) && intersection.intersect(this);
		}
		// If this line is vertical but s is not, call intersect on s 
		if (this.slope() == Float.MAX_VALUE) {
			return s.intersect(this);
		}
		
		// Solve for the intersection point by taking the difference of the two linear equations
		// This program uses elimination to computer the intersection point of the two lines
		float mDifference = s.slope() - this.slope();
		float bDifference = s.intercept() - this.intercept(); 
		
		if (mDifference == 0) {
			if (bDifference == 0) {
				// If mDifference and bDifference are 0, then both lines have the same linear equations
				// They intersect if their domains (and consequently ranges) overlap
				return Helper.overlap(this.getDomain(), s.getDomain());
			}
			// If mDifference is 0 but bDifference is not, the lines have the same slope but different intercepts
			// The lines are parallel and do not intersect
			return false; 
		}
		
		// Calculate the intersection point of the two linear equations
		float xIntersect = - 1 * (bDifference / mDifference);				// 0 = mDiff * xInt + bDiff -> xInt = - bDiff / mDiff
		float yIntersect = this.slope() * xIntersect + this.intercept(); 	// yInt = m * xInt + b
		
		Point intersection = new Point (xIntersect, yIntersect); 
		
		// If the intersection point lies on both line segments, the lines intersect
		return intersection.intersect(this) && intersection.intersect(s);
	}

	@Override
	public boolean intersect(Rectangle s) {
		// Check if either endpoint of the line segment intersects the rectangle
		if (this.getBegin().intersect(s) || this.getEnd().intersect(s)) {
			return true; 
		}
		
		// Check if line segment intersects any of the sides of the rectangle
		for (LineSeg side : s.getSides()) {
			if (this.intersect(side)) {
				return true; 
			}
		}
		
		// If neither test returns true, the line segment and rectangle do not intersect
		return false; 
	}

	@Override
	public boolean intersect(Circle s) {
		// Check if endpoints of line intersect circle
		if (this.getBegin().intersect(s) || this.getEnd().intersect(s)) {
			return true; 
		}
		
		// Compute the slope and y-intercept perpendicular to the line that passes through the center of the circle
		float pSlope = - 1 / this.slope();
		float pIntersept = s.getCenter().getY() - pSlope * s.getCenter().getX();
		
		// Find the intersection point of the line segment with its perpendicular
		float xIntersect = (this.intercept() - pIntersept) / (this.slope() - pSlope);  
		float yIntersect = this.slope() * xIntersect + this.intercept(); 
		
		// This point represents the point on the supporting line closest to the center of the circle
		Point closest = new Point(xIntersect, yIntersect);
		
		// If the closest point does not intersect this, that means it lies on the
		// Supporting line, but not the actual line segment
		if (!closest.intersect(this)) {
			return false; 
		}
		
		// Otherwise, the shapes intersect if closest point intersects the circle
		return closest.intersect(s); 
	}
	
	
	
}
