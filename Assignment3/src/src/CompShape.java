package src;
import java.util.ArrayList; 

public class CompShape extends AbstractShape implements CollisionDetector {

	private ArrayList<CollisionDetector> children; 
			
	public CompShape() {
		this.children = new ArrayList<>(); 
	}
	
	public ArrayList<CollisionDetector> getChildren() {
		return children; 
	}
	
	@Override
	public boolean intersect(Point s) {
		for (CollisionDetector child : children) {
			if (child.intersect(s)) {
				return true; 
			}
		}
		return false; 
	}

	@Override
	public boolean intersect(LineSeg s) {
		for (CollisionDetector child : children) {
			if (child.intersect(s)) {
				return true; 
			}
		}
		return false; 
	}

	@Override
	public boolean intersect(Rectangle s) {
		for (CollisionDetector child : children) {
			if (child.intersect(s)) {
				return true; 
			}
		}
		return false; 
	}

	@Override
	public boolean intersect(Circle s) {
		for (CollisionDetector child : children) {
			if (child.intersect(s)) {
				return true; 
			}
		}
		return false; 
	}
	
	@Override 
	public boolean intersect(CompShape s) {
		for (CollisionDetector child : children) {
			if (child.intersect(s)) {
				return true; 
			}
		}
		return false;  	
	}

	public void addShape(AbstractShape s) {
		children.add((CollisionDetector) s); 
	}
	
	public void removeShape(AbstractShape s) {
		children.remove((CollisionDetector) s); 
	}
	
	public CompShapeIterator getIterator() {
		return new CompShapeIterator(this); 
	}
}
