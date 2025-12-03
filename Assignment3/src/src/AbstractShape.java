package src;

public abstract class AbstractShape {
	private static int numberOfInstances; 
	private boolean marked = false; 
	
	public static int getNumOfInstances() {
		return Point.getNumOfInstances() + LineSeg.getNumOfInstances() +
				Circle.getNumOfInstances() + Rectangle.getNumOfInstances(); 
	}
	
	public boolean getMarked() {
		return marked;
	}
	
	public void setMarked(boolean marked) {
		this.marked = marked; 
	}
}
